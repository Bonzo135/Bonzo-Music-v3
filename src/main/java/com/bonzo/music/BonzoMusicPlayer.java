package com.bonzo.music;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;
import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class BonzoMusicPlayer implements ClientModInitializer {
    private boolean wasPressed;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Only react while playing (mouse grabbed = no screen/chat open)
            boolean inGame = client.player != null && client.mouseHandler.isMouseGrabbed();
            long window = client.getWindow().handle();
            boolean pressed = inGame && GLFW.glfwGetKey(window, GLFW.GLFW_KEY_O) == GLFW.GLFW_PRESS;
            if (pressed && !wasPressed) {
                client.setScreenAndShow(new BonzoMusicScreen());
            }
            wasPressed = pressed;
        });
    }

    static void openYouTubeSearch(String query) throws Exception {
        URI uri = URI.create("https://www.youtube.com/results?search_query="
            + URLEncoder.encode(query, StandardCharsets.UTF_8));
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(uri);
        } else if (isWindows()) {
            new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", uri.toString()).start();
        } else {
            new ProcessBuilder("xdg-open", uri.toString()).start();
        }
    }

    /** Windows virtual-key codes: 0xB0 next, 0xB1 previous, 0xB3 play/pause. */
    static void sendMediaKey(int vk) throws Exception {
        if (isWindows()) {
            String script = "Add-Type -TypeDefinition 'using System;using System.Runtime.InteropServices;"
                + "public class BzK{[DllImport(\"user32.dll\")]public static extern void keybd_event(byte b,byte s,uint f,UIntPtr e);}';"
                + "[BzK]::keybd_event(" + vk + ",0,0,[UIntPtr]::Zero);"
                + "[BzK]::keybd_event(" + vk + ",0,2,[UIntPtr]::Zero)";
            String encoded = Base64.getEncoder().encodeToString(script.getBytes(StandardCharsets.UTF_16LE));
            new ProcessBuilder("powershell", "-NoProfile", "-NonInteractive", "-EncodedCommand", encoded).start();
        } else {
            String cmd = vk == 0xB0 ? "next" : vk == 0xB1 ? "previous" : "play-pause";
            new ProcessBuilder("playerctl", cmd).start();
        }
    }

    private static boolean isWindows() {
        return System.getProperty("os.name", "").toLowerCase().contains("win");
    }
}
