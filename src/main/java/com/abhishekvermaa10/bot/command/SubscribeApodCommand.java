package com.abhishekvermaa10.bot.command;

import com.abhishekvermaa10.dto.telegram.TelegramSubscriberDTO;
import com.abhishekvermaa10.service.ApodSubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;

@RequiredArgsConstructor
@Component
public class SubscribeApodCommand extends AbstractCommand {

    private final ApodSubscriptionService apodSubscriptionService;

    @Override
    protected BotCommandType command() {
        return BotCommandType.SUBSCRIBE_APOD;
    }

    @Override
    protected BotApiMethod<?> doHandle(Update update) {
        Message message = update.getMessage();
        TelegramSubscriberDTO telegramSubscriberDTO = TelegramSubscriberDTO.builder()
                .chatId(message.getChatId())
                .userId(message.getFrom().getId())
                .username(message.getFrom().getUserName())
                .firstName(message.getFrom().getFirstName())
                .lastName(message.getFrom().getLastName())
                .build();
        boolean subscribed = apodSubscriptionService.subscribe(telegramSubscriberDTO);
        String chatId = telegramSubscriberDTO.getChatId().toString();
        String text = subscribed
                ? "🔔 You are now subscribed to the daily Astronomy Picture of the Day."
                : "ℹ️ You are already subscribed to the daily Astronomy Picture of the Day.";
        return new SendMessage(chatId, text);
    }

}
