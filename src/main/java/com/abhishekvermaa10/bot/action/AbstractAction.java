package com.abhishekvermaa10.bot.action;

import com.abhishekvermaa10.dto.telegram.CooldownResultDTO;
import com.abhishekvermaa10.dto.telegram.TelegramSubscriberDTO;
import com.abhishekvermaa10.service.ApodSubscriptionService;
import com.abhishekvermaa10.service.CommandCooldownService;
import org.springframework.beans.factory.annotation.Autowired;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

public abstract class AbstractAction implements BotAction {

    @Autowired
    private CommandCooldownService commandCooldownService;

    @Autowired
    private ApodSubscriptionService apodSubscriptionService;

    protected abstract String action();

    protected abstract BotApiMethod<?> doHandle(Update update);

    @Override
    public boolean supports(Update update) {
        return update.hasCallbackQuery()
                && action().equals(update.getCallbackQuery().getData());
    }

    @Override
    public BotApiMethod<?> handle(Update update) {
        recordCallbackUser(update);
        String chatId = update.getCallbackQuery()
                .getMessage()
                .getChatId()
                .toString();
        CooldownResultDTO result = commandCooldownService.check(chatId);
        if (!result.isAllowed()) {
            return new SendMessage(
                    chatId,
                    "⏳ Please wait " + result.getRemainingSeconds()
                            + " seconds before requesting again."
            );
        }
        return doHandle(update);
    }

    private void recordCallbackUser(Update update) {
        TelegramSubscriberDTO subscriber = TelegramSubscriberDTO.builder()
                .chatId(update.getCallbackQuery().getMessage().getChatId())
                .userId(update.getCallbackQuery().getFrom().getId())
                .username(update.getCallbackQuery().getFrom().getUserName())
                .firstName(update.getCallbackQuery().getFrom().getFirstName())
                .lastName(update.getCallbackQuery().getFrom().getLastName())
                .build();
        apodSubscriptionService.recordUser(subscriber);
    }
}
