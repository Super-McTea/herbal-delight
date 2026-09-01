package net.supermctea.herbaldelight;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.supermctea.herbaldelight.loot.ModLootModifiers;
import net.supermctea.herbaldelight.services.ForgeRegistryHelper;

@Mod(Constants.MOD_ID)
public class HerbalDelight {

    public static IEventBus eventBus;

    public HerbalDelight(FMLJavaModLoadingContext context) {

        eventBus = context.getModEventBus();
    
        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.
    
        // Use Forge to bootstrap the Common mod.
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();

        ForgeRegistryHelper.register(eventBus);
        ModLootModifiers.register(eventBus);
    }
}