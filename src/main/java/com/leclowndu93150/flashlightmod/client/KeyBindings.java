package com.leclowndu93150.flashlightmod.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    public static final String KEY_CATEGORY = "key.categories.flashlightmod";
    
    public static final KeyMapping TOGGLE_FLASHLIGHT = new KeyMapping(
        "key.flashlightmod.toggle",
        KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_G,
        KEY_CATEGORY
    );
}
