package com.abhishekvermaa10.service;

import java.time.LocalDate;

public interface ApodService {

    String getTodayApod();

    String getApodByDate(LocalDate date);

    String getApodNotification();

}
