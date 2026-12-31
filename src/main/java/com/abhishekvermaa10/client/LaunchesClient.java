package com.abhishekvermaa10.client;

import com.abhishekvermaa10.dto.launches.LaunchResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Slf4j
@RequiredArgsConstructor
@Component
public class LaunchesClient {

    private final RestClient restClient;

    @Value("${launches.url}")
    private String launchesUrl;

    public LaunchResponseDTO getUpcomingLaunches() {
        try {
            return restClient.get()
                    .uri(launchesUrl)
                    .retrieve()
                    .body(LaunchResponseDTO.class);
        } catch (RestClientResponseException exception) {
            log.error("Launches API returned status {}: {}", exception.getStatusCode().value(), exception.getResponseBodyAsString(), exception);
            return null;
        } catch (Exception exception) {
            log.error("Error calling launches API", exception);
            return null;
        }
    }

}
