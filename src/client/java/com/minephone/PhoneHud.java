
package com.minephone;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class PhoneHud {

    public static void register() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath(
                "minephone", "phone_hud"
            ),
            (graphics, tickCounter) -> render(graphics)
        );
    }

    private static void render(GuiGraphicsExtractor graphics) {

        if (!MinePhoneClient.phoneOpen) return;

        Minecraft client = Minecraft.getInstance();

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();

        int x = width / 2;
        int y = height / 2;

        graphics.fill(
            x - 100, y - 120,
            x + 100, y + 120,
            0xEE101A18
        );

        graphics.fill(
            x - 100, y - 120,
            x + 100, y - 85,
            0xFF26794C
        );

        graphics.centeredText(
            client.font,
            "MINEPHONE",
            x, y - 108,
            0xFFFFFFFF
        );

        graphics.centeredText(
            client.font,
            "9:41 | ONLINE",
            x, y - 68,
            0xFF8CE6A0
        );

        String[] apps = {
            "PHONE", "FACETIME",
            "MESSAGES", "CAMERA",
            "GALLERY", "SETTINGS"
        };

        int[][] positions = {
            {-50, -25}, {50, -25},
            {-50, 20}, {50, 20},
            {-50, 65}, {50, 65}
        };

        for (int i = 0; i < apps.length; i++) {

            int ax = x + positions[i][0];
            int ay = y + positions[i][1];

            graphics.fill(
                ax - 42, ay - 13,
                ax + 42, ay + 13,
                0xFF285B40
            );

            graphics.centeredText(
                client.font,
                apps[i],
                ax, ay - 4,
                0xFFFFFFFF
            );
        }

        graphics.centeredText(
            client.font,
            "PRESS P TO CLOSE",
            x, y + 103,
            0xFF9BC8A8
        );
    }
}
