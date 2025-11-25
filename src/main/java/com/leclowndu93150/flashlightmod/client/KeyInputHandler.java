package com.leclowndu93150.flashlightmod.client;

import com.leclowndu93150.flashlightmod.Flashlightmod;
import com.leclowndu93150.flashlightmod.network.ModNetwork;
import com.leclowndu93150.flashlightmod.network.ToggleFlashlightPacket;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Flashlightmod.MODID, value = Dist.CLIENT)
public class KeyInputHandler {
    
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            while (KeyBindings.TOGGLE_FLASHLIGHT.consumeClick()) {
                ModNetwork.CHANNEL.sendToServer(new ToggleFlashlightPacket());
            }
        }
    }
}
