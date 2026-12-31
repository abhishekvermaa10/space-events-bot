package com.abhishekvermaa10.service;

import com.abhishekvermaa10.dto.telegram.TelegramSubscriberDTO;

import java.util.Set;

public interface ApodSubscriptionService {

    boolean subscribe(TelegramSubscriberDTO telegramSubscriber);

    boolean unsubscribe(TelegramSubscriberDTO telegramSubscriber);

    void recordUser(TelegramSubscriberDTO telegramSubscriber);

    Set<TelegramSubscriberDTO> getAllSubscribers();

}
