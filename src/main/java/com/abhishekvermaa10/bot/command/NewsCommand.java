package com.abhishekvermaa10.bot.command;

import com.abhishekvermaa10.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@RequiredArgsConstructor
@Component
public class NewsCommand extends AbstractCommand {

    private final NewsService newsService;

    @Override
    protected BotCommandType command() {
        return BotCommandType.NEWS;
    }

    @Override
    protected BotApiMethod<?> doHandle(Update update) {
        String chatId = update.getMessage()
                .getChatId()
                .toString();
        String text = newsService.getLatestNews();
        return new SendMessage(chatId, text);
    }

}
