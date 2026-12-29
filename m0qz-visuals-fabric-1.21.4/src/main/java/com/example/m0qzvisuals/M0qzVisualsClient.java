package com.example.m0qzvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class M0qzVisualsClient implements ClientModInitializer {
    private static boolean hudEnabled = true;
    private static KeyBinding toggleHudKey;

    @Override
    public void onInitializeClient() {
        toggleHudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.m0qz_visuals.toggle_hud",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.m0qz_visuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleHudKey.wasPressed()) {
                hudEnabled = !hudEnabled;
                if (client.player != null) {
                    client.player.sendMessage(
                            Text.literal("M0QZ Visuals HUD: " + (hudEnabled ? "WLACZONY" : "WYLACZONY")),
                            true
                    );
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (!hudEnabled) {
                return;
            }
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.options.hudHidden || client.player == null) {
                return;
            }

            String title = "M0QZ VISUALS";
            String fpsText = "FPS: " + client.getCurrentFps();

            int x = 8;
            int y = 8;
            drawContext.fill(x - 4, y - 4, x + 110, y + 26, 0x88000000);
            drawContext.drawTextWithShadow(client.textRenderer, title, x, y, 0xFF00E5FF);
            drawContext.drawTextWithShadow(client.textRenderer, fpsText, x, y + 12, 0xFFFFFFFF);
        });
    }
}
