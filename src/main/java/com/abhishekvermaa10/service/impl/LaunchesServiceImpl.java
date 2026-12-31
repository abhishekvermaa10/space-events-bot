package com.abhishekvermaa10.service.impl;

import com.abhishekvermaa10.client.LaunchesClient;
import com.abhishekvermaa10.dto.launches.LaunchResponseDTO;
import com.abhishekvermaa10.dto.launches.LaunchResultDTO;
import com.abhishekvermaa10.service.LaunchesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class LaunchesServiceImpl implements LaunchesService {

    private final LaunchesClient launchesClient;

    @Override
    public String getUpcomingLaunches() {
        LaunchResponseDTO launchResponseDTO = launchesClient.getUpcomingLaunches();
        if (launchResponseDTO == null || launchResponseDTO.getResult() == null || launchResponseDTO.getResult().isEmpty()) {
            return "🚀 No upcoming launches available right now.";
        }
        return launchResponseDTO.getResult()
                .stream()
                .map(this::formatInformation)
                .collect(Collectors.joining("\n"));
    }

    private String formatInformation(LaunchResultDTO launchResult) {
        return """
                🚀 %s
                """.formatted(
                launchResult.getLaunchDescription()
                );
    }

}
