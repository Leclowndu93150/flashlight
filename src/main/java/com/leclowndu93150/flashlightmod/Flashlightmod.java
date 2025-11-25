package com.leclowndu93150.flashlightmod;

import com.leclowndu93150.flashlightmod.curios.FlashlightCurioItem;
import com.leclowndu93150.flashlightmod.item.BatteryItem;
import com.leclowndu93150.flashlightmod.network.ModNetwork;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Flashlightmod.MODID)
public class Flashlightmod {

    public static final String MODID = "flashlightmod";
    private static final Logger LOGGER = LogUtils.getLogger();
    
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Item> FLASHLIGHT = ITEMS.register("flashlight", () -> new FlashlightCurioItem(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> BATTERY = ITEMS.register("battery", () -> new BatteryItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<CreativeModeTab> FLASHLIGHT_TAB = CREATIVE_MODE_TABS.register("flashlight_tab", () -> CreativeModeTab.builder().withTabsBefore(CreativeModeTabs.TOOLS_AND_UTILITIES).icon(() -> FLASHLIGHT.get().getDefaultInstance()).displayItems((parameters, output) -> {
        output.accept(FLASHLIGHT.get());
        output.accept(BATTERY.get());
    }).build());

    public Flashlightmod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);

        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(ModNetwork::register);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(FLASHLIGHT);
            event.accept(BATTERY);
        }
    }

}
