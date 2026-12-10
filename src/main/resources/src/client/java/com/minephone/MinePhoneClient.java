
package com.minephone;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.KeyEvent;

public class MinePhoneClient implements ClientModInitializer {

    private static KeyMapping phoneKey;
    public static boolean phoneOpen = false;

    @Override
    public void onInitializeClient() {

        var category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("minephone", "phone")
        );

        phoneKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.minephone.open",
                80,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (phoneKey.consumeClick()) {
                phoneOpen = !phoneOpen;

                if (client.player != null) {
                    client.player.displayClientMessage(
                        Component.literal(
                            phoneOpen ? "MinePhone opened!" : "MinePhone closed!"
                        ),
                        true
                    );
                }
            }
        });
    }
}
