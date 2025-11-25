package com.leclowndu93150.flashlightmod;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = Flashlightmod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.IntValue LIGHT_RANGE = BUILDER
        .comment("Maximum light range in blocks")
        .defineInRange("lightRange", 20, 5, 50);

    private static final ForgeConfigSpec.IntValue MAX_BATTERY = BUILDER
        .comment("Maximum battery capacity in ticks (24000 = 1 Minecraft day)")
        .defineInRange("maxBattery", 24000, 1000, 100000);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static int lightRange;
    public static int maxBattery;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        lightRange = LIGHT_RANGE.get();
        maxBattery = MAX_BATTERY.get();
    }
}
