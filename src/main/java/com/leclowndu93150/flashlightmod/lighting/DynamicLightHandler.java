package com.leclowndu93150.flashlightmod.lighting;

import com.leclowndu93150.flashlightmod.Flashlightmod;
import com.leclowndu93150.flashlightmod.item.FlashlightItem;
import com.leclowndu93150.flashlightmod.util.CuriosHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = Flashlightmod.MODID, value = Dist.CLIENT)
public class DynamicLightHandler {
    private static final Map<BlockPos, Integer> lightSources = new HashMap<>();
    private static final int MAX_LIGHT_DISTANCE = 20;
    private static int tickCounter = 0;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            tickCounter++;
            if (tickCounter % 2 == 0) {
                updateDynamicLights();
            }
        }
    }

    private static void updateDynamicLights() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            return;
        }

        Player player = mc.player;
        Level level = mc.level;
        
        lightSources.clear();

        ItemStack flashlight = findFlashlight(player);
        if (!flashlight.isEmpty() && FlashlightItem.isEnabled(flashlight)) {
            Vec3 playerPos = player.getEyePosition(1.0F);
            Vec3 lookVec = player.getLookAngle();
            
            for (int i = 1; i <= MAX_LIGHT_DISTANCE; i++) {
                Vec3 targetPos = playerPos.add(lookVec.scale(i));
                BlockPos blockPos = new BlockPos((int)targetPos.x, (int)targetPos.y, (int)targetPos.z);
                
                if (level.isLoaded(blockPos)) {
                    int lightLevel = calculateLightLevel(i);
                    if (lightLevel > 0) {
                        lightSources.put(blockPos, lightLevel);
                    }
                    
                    if (!level.getBlockState(blockPos).isAir() && !level.getBlockState(blockPos).canOcclude()) {
                        break;
                    }
                }
            }
        }
    }

    private static int calculateLightLevel(int distance) {
        if (distance <= 5) {
            return 15;
        } else if (distance <= 10) {
            return 12;
        } else if (distance <= 15) {
            return 9;
        } else if (distance <= 20) {
            return 6;
        }
        return 0;
    }

    private static ItemStack findFlashlight(Player player) {
        ItemStack mainHand = player.getMainHandItem();
        if (mainHand.getItem() instanceof FlashlightItem) {
            return mainHand;
        }

        ItemStack offHand = player.getOffhandItem();
        if (offHand.getItem() instanceof FlashlightItem) {
            return offHand;
        }

        return CuriosHelper.findFlashlightInCurios(player);
    }

    public static int getLightLevel(BlockPos pos) {
        return lightSources.getOrDefault(pos, 0);
    }
}
