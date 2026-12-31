package com.abhishekvermaa10.bot.ui;

import com.abhishekvermaa10.bot.action.CallbackAction;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.List;

public class KeyboardFactory {

    public static InlineKeyboardMarkup mainMenu() {
        InlineKeyboardButton apodButton = InlineKeyboardButton.builder()
                .text("🪐 Picture of the Day")
                .callbackData(CallbackAction.APOD.value())
                .build();
        InlineKeyboardButton launchesButton = InlineKeyboardButton.builder()
                .text("🚀 Launches")
                .callbackData(CallbackAction.LAUNCHES.value())
                .build();
        InlineKeyboardButton asteroidsButton = InlineKeyboardButton.builder()
                .text("☄️ Asteroids")
                .callbackData(CallbackAction.ASTEROIDS.value())
                .build();
        InlineKeyboardButton newsButton = InlineKeyboardButton.builder()
                .text("📰 News")
                .callbackData(CallbackAction.NEWS.value())
                .build();
        return InlineKeyboardMarkup.builder()
                .keyboard(List.of(
                        List.of(apodButton),
                        List.of(launchesButton, asteroidsButton, newsButton)
                ))
                .build();
    }

}
