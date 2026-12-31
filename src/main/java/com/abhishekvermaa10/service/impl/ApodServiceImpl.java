package com.abhishekvermaa10.service.impl;

import com.abhishekvermaa10.client.ApodClient;
import com.abhishekvermaa10.dto.apod.ApodResponseDTO;
import com.abhishekvermaa10.service.ApodService;
import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
@Service
public class ApodServiceImpl implements ApodService {

    private final ApodClient apodClient;

    @Value("${app.timezone}")
    private String appTimezone;

    private static final LocalDate FIRST_APOD_DATE = LocalDate.of(1995, 6, 16);

    private static final DateTimeFormatter NASA_DATE = DateTimeFormatter.ofPattern("yyMMdd");

    private static final DateTimeFormatter HUMAN_DATE = DateTimeFormatter.ofPattern("MMMM d, yyyy");

    @Override
    public String getTodayApod() {
        ApodResponseDTO apodResponseDTO = fetchApod(today());
        return formatInformation(apodResponseDTO);
    }

    @Override
    public String getApodByDate(LocalDate date) {
        if (date.isAfter(today())) {
            throw new IllegalArgumentException("APOD isn’t available for future dates (no time travel yet 😁). If you’d like, you can subscribe to daily updates using /subscribe_apod and get the new APOD every day at 5:00 AM UTC.");
        }
        if (date.isBefore(FIRST_APOD_DATE)) {
            throw new IllegalArgumentException("The first APOD was published on June 16, 1995. Want to see how it all began?");
        }
        ApodResponseDTO apodResponseDTO = fetchApod(date);
        return formatInformation(apodResponseDTO);
    }

    @Override
    public String getApodNotification() {
        ApodResponseDTO apodResponseDTO = fetchApod(today());
        return formatNotificationInformation(apodResponseDTO);
    }

    @Cacheable(value = "apod", key = "#date", unless = "#result == null")
    public ApodResponseDTO fetchApod(LocalDate date) {
        String strDate = date.format(NASA_DATE);
        ApodResponseDTO apodResponseDTO = apodClient.getApod(strDate);
        if (apodResponseDTO == null) {
            strDate = date.format(HUMAN_DATE);
            throw new IllegalStateException(String.format("APOD not published for %s", strDate));
        }
        return apodResponseDTO;
    }

    private String formatInformation(ApodResponseDTO apod) {
        LocalDate apodDate = LocalDate.parse(apod.getDate());
        String explanation = cleanExplanation(apod.getExplanation());
        if(apodDate.isEqual(today())) {
            return """
                🪐 Astronomy Picture of the Day: %s

                %s

                🔗 %s

                ℹ️ Tip: Use /apod DD.MM.YYYY to view APOD for a specific date (e.g. /apod 16.06.1995).
                
                🔔 Want daily notifications?
                   Use /subscribe_apod to receive the APOD every day shortly after midnight New York time.
                """.formatted(
                    apod.getTitle(),
                    explanation,
                    apod.getHdurl()
            );
        } else {
            return """
                    🪐 %s was published on %s
                    
                    %s
                    
                    🔗 %s
                    
                    ℹ️ Tip: Use /apod to view APOD for today.
                    
                    🔔 Want daily notifications?
                       Use /subscribe_apod to receive the APOD every day shortly after midnight New York time.
                    """.formatted(
                    apod.getTitle(),
                    apodDate.format(HUMAN_DATE),
                    explanation,
                    apod.getHdurl()
            );
        }
    }

    private String formatNotificationInformation(ApodResponseDTO apod) {
        String explanation = cleanExplanation(apod.getExplanation());
        return """
                🪐 Astronomy Picture of the Day is live: %s

                %s
                    
                🔗 %s

                ℹ️ Tip: Use /apod to view APOD details or /unsubscribe_apod to stop notifications.
                """.formatted(
                apod.getTitle(),
                explanation,
                apod.getHdurl()
        );
    }

    private String cleanExplanation(String explanation) {
        if (explanation == null) {
            return "";
        }
        return Jsoup.parse(explanation.replace("\\\\", "\\")).text();
    }

    private LocalDate today() {
        return LocalDate.now(ZoneId.of(appTimezone));
    }

}
