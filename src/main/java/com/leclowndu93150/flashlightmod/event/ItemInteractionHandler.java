package com.leclowndu93150.flashlightmod.event;

import com.leclowndu93150.flashlightmod.Flashlightmod;
import com.leclowndu93150.flashlightmod.item.BatteryItem;
import com.leclowndu93150.flashlightmod.item.FlashlightItem;
import com.leclowndu93150.flashlightmod.util.CuriosHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Flashlightmod.MODID)
public class ItemInteractionHandler {
    
    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack heldItem = event.getItemStack();
        InteractionHand hand = event.getHand();
        
        if (heldItem.getItem() instanceof BatteryItem) {
            ItemStack offhandItem = player.getItemInHand(hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
            
            if (offhandItem.getItem() instanceof FlashlightItem) {
                if (!player.level().isClientSide) {
                    ItemStack usedBattery = BatteryItem.rechargeFlashlight(offhandItem, heldItem, player);
                    player.setItemInHand(hand, usedBattery);
                }
                event.setCanceled(true);
                return;
            }
            
            ItemStack curiosFlashlight = CuriosHelper.findFlashlightInCurios(player);
            if (!curiosFlashlight.isEmpty()) {
                if (!player.level().isClientSide) {
                    ItemStack usedBattery = BatteryItem.rechargeFlashlight(curiosFlashlight, heldItem, player);
                    player.setItemInHand(hand, usedBattery);
                }
                event.setCanceled(true);
            }
        }
    }
}
