package com.abhishekvermaa10.bot.command;

import com.abhishekvermaa10.service.LaunchesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@RequiredArgsConstructor
@Component
public class LaunchesCommand extends AbstractCommand {

    private final LaunchesService launchesService;

    @Override
    protected BotCommandType command() {
        return BotCommandType.LAUNCHES;
    }

    @Override
    protected SendMessage doHandle(Update update) {
        String chatId = update.getMessage()
                .getChatId()
                .toString();
        String text = launchesService.getUpcomingLaunches();
        return new SendMessage(chatId, text);
    }

}
