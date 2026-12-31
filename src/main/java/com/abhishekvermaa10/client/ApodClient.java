package com.abhishekvermaa10.client;

import com.abhishekvermaa10.dto.apod.ApodResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Component
@Slf4j
public class ApodClient {

    private final RestClient restClient;

    @Value("${apod.url}")
    private String apodUrl;

    public ApodResponseDTO getApod(String date) {
        try {
            return restClient.get()
                    .uri(apodUrl + date)
                    .retrieve()
                    .body(ApodResponseDTO.class);
        } catch (RestClientResponseException exception) {
            log.error("APOD API returned status {} for date {}: {}", exception.getStatusCode().value(), date, exception.getResponseBodyAsString(), exception);
            return null;
        } catch (Exception exception) {
            log.error("Error calling APOD API for date {}", date, exception);
            return null;
        }
    }

}
