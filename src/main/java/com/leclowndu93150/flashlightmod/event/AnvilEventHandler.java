package com.leclowndu93150.flashlightmod.event;

import com.leclowndu93150.flashlightmod.Flashlightmod;
import com.leclowndu93150.flashlightmod.item.BatteryItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Flashlightmod.MODID)
public class AnvilEventHandler {
    
    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();
        
        if (left.getItem() instanceof BatteryItem && right.getItem() instanceof BatteryItem) {
            int leftCharge = BatteryItem.getCharge(left);
            int rightCharge = BatteryItem.getCharge(right);
            int totalCharge = leftCharge + rightCharge;
            
            if (totalCharge > leftCharge) {
                ItemStack result = left.copy();
                BatteryItem.setCharge(result, Math.min(totalCharge, BatteryItem.MAX_CHARGE));
                
                event.setOutput(result);
                event.setCost(1);
                event.setMaterialCost(1);
            }
        }
    }
}
