
package com.minephone;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class MinePhoneClient implements ClientModInitializer {

    public static boolean phoneOpen = false;

    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("minephone", "main")
        );

    @Override
    public void onInitializeClient() {

        KeyMapping phoneKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.minephone.open",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_P,
                CATEGORY
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (phoneKey.consumeClick()) {
                phoneOpen = !phoneOpen;
            }
        });
    }
}
