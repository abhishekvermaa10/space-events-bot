package com.abhishekvermaa10.scheduler;

import com.abhishekvermaa10.bot.SpaceTelegramBot;
import com.abhishekvermaa10.dto.telegram.TelegramSubscriberDTO;
import com.abhishekvermaa10.service.ApodService;
import com.abhishekvermaa10.service.ApodSubscriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

import java.util.Set;

@Slf4j
@RequiredArgsConstructor
@Component
public class ApodNotificationScheduler {

    private final ApodSubscriptionService apodSubscriptionService;

    private final ApodService apodService;

    private final SpaceTelegramBot spaceTelegramBot;

    @Scheduled(cron = "0 10 0 * * *", zone = "${app.timezone}")
    public void sendDailyApodNotification() {
        Set<TelegramSubscriberDTO> subscribers = apodSubscriptionService.getAllSubscribers();
        if (subscribers.isEmpty()) {
            log.info("No APOD subscribers, skipping notification");
            return;
        }
        String text;
        try {
            text = apodService.getApodNotification();
        } catch (Exception e) {
            log.error("Failed to fetch APOD for notification", e);
            return;
        }
        for (TelegramSubscriberDTO subscriber : subscribers) {
            if (subscriber.isSubscribed()) {
                try {
                    String chatId = subscriber.getChatId().toString();
                    SendMessage message = new SendMessage(chatId, text);
                    spaceTelegramBot.execute(message);
                    log.info("Sent APOD notification to {}", subscriber);
                } catch (Exception e) {
                    log.error("Failed to send APOD notification to {}", subscriber, e);
                }
            }
        }
    }

}
