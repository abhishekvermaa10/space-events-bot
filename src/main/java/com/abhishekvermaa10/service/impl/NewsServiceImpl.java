package com.abhishekvermaa10.service.impl;

import com.abhishekvermaa10.client.NewsClient;
import com.abhishekvermaa10.dto.news.NewsArticleDTO;
import com.abhishekvermaa10.dto.news.NewsResponseDTO;
import com.abhishekvermaa10.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class NewsServiceImpl implements NewsService {

    private final NewsClient newsClient;

    private static final DateTimeFormatter HUMAN_DATE_TIME = DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' hh:mm:ss a 'UTC'");

    @Override
    public String getLatestNews() {
        NewsResponseDTO newsResponseDTO = newsClient.getLatestNews();
        if (newsResponseDTO == null || newsResponseDTO.getResults() == null || newsResponseDTO.getResults().isEmpty()) {
            return "📰 No space news available right now.";
        }
        return newsResponseDTO.getResults()
                .stream()
                .map(this::formatArticle)
                .collect(Collectors.joining("\n\n"));
    }

    private String formatArticle(NewsArticleDTO article) {
        Instant instant = Instant.parse(article.getPublishedAt());
        ZonedDateTime dateTime = instant.atZone(ZoneOffset.UTC);
        return """
                📰 %s
                🏢 %s
                📅 %s

                %s

                🔗 %s
                """.formatted(
                article.getTitle(),
                article.getNewsSite(),
                dateTime.format(HUMAN_DATE_TIME),
                article.getSummary(),
                article.getUrl()
        );
    }

}
