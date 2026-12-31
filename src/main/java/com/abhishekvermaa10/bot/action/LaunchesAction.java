package com.abhishekvermaa10.bot.action;

import com.abhishekvermaa10.service.LaunchesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@RequiredArgsConstructor
@Component
public class LaunchesAction extends AbstractAction {

    private final LaunchesService launchesService;

    @Override
    protected String action() {
        return CallbackAction.LAUNCHES.value();
    }

    @Override
    protected SendMessage doHandle(Update update) {
        String chatId = update.getCallbackQuery()
                .getMessage()
                .getChatId()
                .toString();
        String text = launchesService.getUpcomingLaunches();
        return new SendMessage(chatId, text);
    }

}
