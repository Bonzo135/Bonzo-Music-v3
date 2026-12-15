package com.bonzo.music;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public final class BonzoMusicScreen extends Screen {
    private static final int VK_PREV = 0xB1, VK_PLAY_PAUSE = 0xB3, VK_NEXT = 0xB0;
    private EditBox search;
    private String status = "Search a song; playback opens in your browser.";

    public BonzoMusicScreen() {
        super(Component.literal("Bonzo Music"));
    }

    @Override protected void init() {
        int left = (width - 310) / 2;
        int top = (height - 190) / 2;
        search = new EditBox(font, left + 20, top + 48, 270, 22, Component.literal("Song or artist"));
        search.setMaxLength(160);
        search.setHint(Component.literal("Search YouTube..."));
        addRenderableWidget(search);

        addRenderableWidget(Button.builder(Component.literal("Search YouTube"), b -> {
            String query = search.getValue().trim();
            if (query.isEmpty()) { status = "Enter a song or artist."; return; }
            try {
                BonzoMusicPlayer.openYouTubeSearch(query);
                status = "YouTube search opened in your browser.";
            } catch (Exception e) { status = "Could not open browser: " + e.getMessage(); }
        }).bounds(left + 20, top + 80, 270, 22).build());

        addRenderableWidget(Button.builder(Component.literal("Previous"), b -> media(VK_PREV))
            .bounds(left + 20, top + 116, 84, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Play / Pause"), b -> media(VK_PLAY_PAUSE))
            .bounds(left + 112, top + 116, 86, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Next"), b -> media(VK_NEXT))
            .bounds(left + 206, top + 116, 84, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose())
            .bounds(left + 115, top + 151, 80, 20).build());
        setInitialFocus(search);
    }

    private void media(int key) {
        try { BonzoMusicPlayer.sendMediaKey(key); status = "Media command sent to your active player."; }
        catch (Exception e) { status = "Media keys unavailable: " + e.getMessage(); }
    }

    @Override public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);
        int left = (width - 310) / 2, top = (height - 190) / 2;
        graphics.fill(left, top, left + 310, top + 190, 0xF0181224);
        graphics.fill(left, top, left + 310, top + 3, 0xFFB56CFF);
        graphics.centeredText(font, "BONZO MUSIC", width / 2, top + 16, 0xFFE5C8FF);
        graphics.centeredText(font, "YouTube search \u2022 external playback", width / 2, top + 34, 0xFFBBAACB);
        graphics.centeredText(font, status, width / 2, top + 178, 0xFFD8CBE5);
    }

    @Override public boolean isPauseScreen() { return false; }
}