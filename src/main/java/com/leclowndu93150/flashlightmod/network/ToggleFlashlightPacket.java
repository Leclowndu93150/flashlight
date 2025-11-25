package com.leclowndu93150.flashlightmod.network;

import com.leclowndu93150.flashlightmod.item.FlashlightItem;
import com.leclowndu93150.flashlightmod.util.CuriosHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ToggleFlashlightPacket {
    
    public ToggleFlashlightPacket() {
    }

    public static void encode(ToggleFlashlightPacket msg, FriendlyByteBuf buf) {
    }

    public static ToggleFlashlightPacket decode(FriendlyByteBuf buf) {
        return new ToggleFlashlightPacket();
    }

    public static void handle(ToggleFlashlightPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                ItemStack flashlight = CuriosHelper.findFlashlightInCurios(player);
                if (!flashlight.isEmpty() && flashlight.getItem() instanceof FlashlightItem) {
                    FlashlightItem.toggleFlashlight(flashlight, player);
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
