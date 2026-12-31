package com.abhishekvermaa10.service.impl;

import com.abhishekvermaa10.dto.telegram.CooldownResultDTO;
import com.abhishekvermaa10.service.CommandCooldownService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CommandCooldownServiceImpl implements CommandCooldownService {

    private final ConcurrentHashMap<String, Instant> lastExecution = new ConcurrentHashMap<>();

    private static final Duration COOLDOWN = Duration.ofSeconds(10);

    @Override
    public CooldownResultDTO check(String chatId) {
        Instant now = Instant.now();
        CooldownResultDTO[] result = new CooldownResultDTO[1];
        lastExecution.compute(chatId, (key, last) -> {
            if (last == null) {
                result[0] = new CooldownResultDTO(true, 0);
                return now;
            }
            Duration elapsed = Duration.between(last, now);
            if (elapsed.compareTo(COOLDOWN) >= 0) {
                result[0] = new CooldownResultDTO(true, 0);
                return now;
            }
            long remaining = Math.max(1, COOLDOWN.minus(elapsed).getSeconds());
            result[0] = new CooldownResultDTO(false, remaining);
            return last;
        });
        return result[0];
    }

}
