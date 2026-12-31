package com.abhishekvermaa10.service;

import com.abhishekvermaa10.dto.telegram.CooldownResultDTO;

public interface CommandCooldownService {

    CooldownResultDTO check(String chatId);

}
