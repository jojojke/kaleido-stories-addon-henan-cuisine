package com.henan.cuisine;


import com.henan.cuisine.registry.ModItems;
import com.henan.cuisine.registry.ModCreativeTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(HenanCuisine.MOD_ID)
public class HenanCuisine {
    public static final String MOD_ID = "henan_cuisine";
    private static final Logger LOGGER = LogUtils.getLogger();

    public HenanCuisine() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        LOGGER.info("[{}] loaded", MOD_ID);
    }
}
