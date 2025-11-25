package com.leclowndu93150.flashlightmod.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FlashlightItem extends Item {
    public static final int MAX_BATTERY = 24000;
    private static final String BATTERY_TAG = "Battery";
    private static final String ENABLED_TAG = "Enabled";

    public FlashlightItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        
        if (!level.isClientSide) {
            toggleFlashlight(stack, player);
        }
        
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public static void toggleFlashlight(ItemStack stack, Player player) {
        boolean enabled = isEnabled(stack);
        int battery = getBattery(stack);
        
        if (!enabled && battery <= 0) {
            player.displayClientMessage(Component.translatable("flashlightmod.flashlight.no_battery"), true);
            return;
        }
        
        setEnabled(stack, !enabled);
        String message = !enabled ? "flashlightmod.flashlight.on" : "flashlightmod.flashlight.off";
        player.displayClientMessage(Component.translatable(message), true);
    }

    public static int getBattery(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt(BATTERY_TAG);
    }

    public static void setBattery(ItemStack stack, int amount) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt(BATTERY_TAG, Math.max(0, Math.min(MAX_BATTERY, amount)));
    }

    public static boolean isEnabled(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getBoolean(ENABLED_TAG);
    }

    public static void setEnabled(ItemStack stack, boolean enabled) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putBoolean(ENABLED_TAG, enabled);
        updateCustomModelData(stack, enabled);
    }

    private static void updateCustomModelData(ItemStack stack, boolean enabled) {
        CompoundTag tag = stack.getOrCreateTag();
        if (enabled) {
            tag.putInt("CustomModelData", 1);
        } else {
            tag.remove("CustomModelData");
        }
    }

    public static void drainBattery(ItemStack stack) {
        int battery = getBattery(stack);
        if (battery > 0) {
            setBattery(stack, battery - 1);
        }
        if (battery - 1 <= 0) {
            setEnabled(stack, false);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        int battery = getBattery(stack);
        int percentage = (battery * 100) / MAX_BATTERY;
        tooltip.add(Component.translatable("flashlightmod.flashlight.battery", percentage));
        
        if (isEnabled(stack)) {
            tooltip.add(Component.translatable("flashlightmod.flashlight.status.on"));
        } else {
            tooltip.add(Component.translatable("flashlightmod.flashlight.status.off"));
        }
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        int battery = getBattery(stack);
        return Math.round(13.0F * battery / MAX_BATTERY);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        int battery = getBattery(stack);
        float ratio = (float) battery / MAX_BATTERY;
        return battery <= 0 ? 0xFF0000 : (ratio > 0.5f ? 0x00FF00 : 0xFFFF00);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }
}
