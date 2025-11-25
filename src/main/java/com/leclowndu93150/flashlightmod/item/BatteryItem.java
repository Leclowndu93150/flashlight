package com.leclowndu93150.flashlightmod.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BatteryItem extends Item {
    public static final int MAX_CHARGE = 24000;
    private static final String CHARGE_TAG = "Charge";

    public BatteryItem(Properties properties) {
        super(properties);
    }

    public static int getCharge(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (!tag.contains(CHARGE_TAG)) {
            tag.putInt(CHARGE_TAG, MAX_CHARGE);
        }
        return tag.getInt(CHARGE_TAG);
    }

    public static void setCharge(ItemStack stack, int charge) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt(CHARGE_TAG, Math.max(0, Math.min(MAX_CHARGE, charge)));
    }

    public static ItemStack rechargeFlashlight(ItemStack flashlight, ItemStack battery, Player player) {
        int currentBattery = FlashlightItem.getBattery(flashlight);
        int currentCharge = getCharge(battery);
        
        if (currentBattery >= FlashlightItem.MAX_BATTERY) {
            player.displayClientMessage(Component.translatable("flashlightmod.battery.already_full"), true);
            return battery;
        }
        
        if (currentCharge <= 0) {
            player.displayClientMessage(Component.translatable("flashlightmod.battery.empty"), true);
            return battery;
        }
        
        int needed = FlashlightItem.MAX_BATTERY - currentBattery;
        int transferred = Math.min(needed, currentCharge);
        
        FlashlightItem.setBattery(flashlight, currentBattery + transferred);
        
        ItemStack usedBattery = battery.copy();
        setCharge(usedBattery, currentCharge - transferred);
        
        player.displayClientMessage(Component.translatable("flashlightmod.battery.recharged"), true);
        
        return usedBattery;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        int charge = getCharge(stack);
        int percentage = (charge * 100) / MAX_CHARGE;
        tooltip.add(Component.translatable("flashlightmod.battery.charge", percentage));
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return getCharge(stack) < MAX_CHARGE;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        int charge = getCharge(stack);
        return Math.round(13.0F * charge / MAX_CHARGE);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        int charge = getCharge(stack);
        float ratio = (float) charge / MAX_CHARGE;
        return charge <= 0 ? 0xFF0000 : (ratio > 0.5f ? 0x00FF00 : 0xFFFF00);
    }
}
