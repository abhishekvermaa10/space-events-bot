package com.abhishekvermaa10.bot;

import com.abhishekvermaa10.bot.action.BotAction;
import com.abhishekvermaa10.bot.command.BotCommand;
import com.abhishekvermaa10.config.TelegramBotProperties;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.List;

@Component
@Slf4j
public class SpaceTelegramBot extends TelegramLongPollingBot {

    private final TelegramBotProperties telegramBotProperties;

    private final List<BotCommand> botCommands;

    private final List<BotAction> botActions;

    public SpaceTelegramBot(TelegramBotProperties telegramBotProperties, List<BotCommand> botCommands, List<BotAction> botActions) {
        super(telegramBotProperties.getToken());
        this.telegramBotProperties = telegramBotProperties;
        this.botCommands = botCommands;
        this.botActions = botActions;
    }

    @Override
    public String getBotUsername() {
        return telegramBotProperties.getUsername();
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasCallbackQuery()) {
            botActions.stream()
                    .filter(a -> a.supports(update))
                    .findFirst()
                    .map(a -> a.handle(update))
                    .ifPresent(this::executeSafely);
            return;
        }
        boolean handled = botCommands.stream()
                .filter(c -> c.supports(update))
                .findFirst()
                .map(c -> {
                    executeSafely(c.handle(update));
                    return true;
                })
                .orElse(false);
        if (!handled) {
            handleUnknownCommand(update);
        }
    }

    private void handleUnknownCommand(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }
        SendMessage message = new SendMessage(
                update.getMessage().getChatId().toString(),
                "🤔 I don’t know this command.\nType /help to see available commands."
        );
        executeSafely(message);
    }

    private void executeSafely(BotApiMethod<?> method) {
        try {
            execute(method);
        } catch (Exception e) {
            log.error("Failed to execute Telegram response", e);
        }
    }

}
