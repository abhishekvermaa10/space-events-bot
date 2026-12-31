package com.abhishekvermaa10.client;

import com.abhishekvermaa10.dto.news.NewsResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Slf4j
@RequiredArgsConstructor
@Component
public class NewsClient {

    private final RestClient restClient;

    @Value("${news.url}")
    private String newsUrl;

    public NewsResponseDTO getLatestNews() {
        try {
            return restClient.get()
                    .uri(newsUrl, uriBuilder -> uriBuilder
                            .queryParam("limit", 5)
                            .queryParam("ordering", "-published_at")
                            .build())
                    .retrieve()
                    .body(NewsResponseDTO.class);
        } catch (RestClientResponseException exception) {
            log.error("News API returned status {}: {}", exception.getStatusCode().value(), exception.getResponseBodyAsString(), exception);
            return null;
        } catch (Exception exception) {
            log.error("Error calling news API", exception);
            return null;
        }
    }

}
