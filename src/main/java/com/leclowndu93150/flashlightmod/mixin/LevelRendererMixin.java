package com.leclowndu93150.flashlightmod.mixin;

import com.leclowndu93150.flashlightmod.lighting.DynamicLightHandler;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    
    @Inject(method = "getLightColor(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)I", at = @At("RETURN"), cancellable = true)
    private static void onGetLightColor(BlockAndTintGetter level, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        int dynamicLight = DynamicLightHandler.getLightLevel(pos);
        if (dynamicLight > 0) {
            int originalLight = cir.getReturnValue();
            int blockLight = (originalLight >> 4) & 15;
            int skyLight = (originalLight >> 20) & 15;
            
            blockLight = Math.max(blockLight, dynamicLight);
            
            int newLight = (skyLight << 20) | (blockLight << 4);
            cir.setReturnValue(newLight);
        }
    }
}
