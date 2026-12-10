
package com.minephone;

import net.fabricmc.fabric.api.client.rendering.v1.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.IdentifiedLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

public class PhoneHud {

    public static void register() {

        HudElementRegistry.addLast(
            IdentifiedLayer.of(
                Identifier.fromNamespaceAndPath(
                    "minephone", "phone_hud"
                ),
                (graphics, tickCounter) -> render(graphics)
            )
        );
    }

    private static void render(GuiGraphics graphics) {

        if (!MinePhoneClient.phoneOpen) return;

        Minecraft client = Minecraft.getInstance();

        int width = client.getWindow().getGuiScaledWidth();
        int height = client.getWindow().getGuiScaledHeight();

        int x = width / 2;
        int y = height / 2;

        // Dark phone background
        graphics.fill(
            x - 95, y - 115,
            x + 95, y + 115,
            0xEE101A18
        );

        // Green header
        graphics.fill(
            x - 95, y - 115,
            x + 95, y - 82,
            0xFF26794C
        );

        graphics.drawCenteredString(
            client.font,
            "MINEPHONE",
            x, y - 103,
            0xFFFFFFFF
        );

        graphics.drawCenteredString(
            client.font,
            "9:41  |  ONLINE",
            x, y - 65,
            0xFF8CE6A0
        );

        // App icons
        String[] apps = {
            "PHONE", "FACETIME",
            "MESSAGES", "CAMERA",
            "GALLERY", "SETTINGS"
        };

        int[][] positions = {
            {-48, -20}, {30, -20},
            {-48, 20}, {30, 20},
            {-48, 60}, {30, 60}
        };

        for (int i = 0; i < apps.length; i++) {

            int ax = x + positions[i][0];
            int ay = y + positions[i][1];

            graphics.fill(
                ax - 29, ay - 13,
                ax + 29, ay + 13,
                0xFF285B40
            );

            graphics.drawCenteredString(
                client.font,
                apps[i],
                ax, ay - 3,
                0xFFFFFFFF
            );
        }

        graphics.drawCenteredString(
            client.font,
            "Press P to close",
            x, y + 100,
            0xFF9BC8A8
        );
    }
}
