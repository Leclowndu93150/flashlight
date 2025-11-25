package com.leclowndu93150.flashlightmod.util;

import com.leclowndu93150.flashlightmod.item.FlashlightItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.Optional;

public class CuriosHelper {
    
    public static ItemStack findFlashlightInCurios(Player player) {
        Optional<SlotResult> slotResult = CuriosApi.getCuriosInventory(player)
            .resolve()
            .flatMap(handler -> handler.findFirstCurio(item -> item.getItem() instanceof FlashlightItem));
        
        return slotResult.map(SlotResult::stack).orElse(ItemStack.EMPTY);
    }
}
