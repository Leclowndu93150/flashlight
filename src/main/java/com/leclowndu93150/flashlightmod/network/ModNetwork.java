package com.leclowndu93150.flashlightmod.network;

import com.leclowndu93150.flashlightmod.Flashlightmod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class ModNetwork {
    private static final String PROTOCOL_VERSION = "1";
    
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(Flashlightmod.MODID, "main"),
        () -> PROTOCOL_VERSION,
        PROTOCOL_VERSION::equals,
        PROTOCOL_VERSION::equals
    );

    public static void register() {
        int id = 0;
        CHANNEL.registerMessage(id++, ToggleFlashlightPacket.class,
            ToggleFlashlightPacket::encode,
            ToggleFlashlightPacket::decode,
            ToggleFlashlightPacket::handle);
    }
}
