package com.leclowndu93150.flashlightmod.curios;

import com.leclowndu93150.flashlightmod.item.FlashlightItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class FlashlightCurioItem extends FlashlightItem implements ICurioItem {
    
    public FlashlightCurioItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        LivingEntity entity = slotContext.entity();
        
        if (!entity.level().isClientSide && isEnabled(stack)) {
            int battery = getBattery(stack);
            if (battery > 0) {
                drainBattery(stack);
            } else {
                setEnabled(stack, false);
            }
        }
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public boolean canUnequip(SlotContext slotContext, ItemStack stack) {
        return true;
    }
}
