package net.supermctea.herbaldelight;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.supermctea.herbaldelight.services.NeoForgeRegistryHelper;

@Mod(Constants.MOD_ID)
public class HerbalDelight {

    public HerbalDelight(IEventBus eventBus) {
    
        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.
    
        // Use Forge to bootstrap the Common mod.
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();

        NeoForgeRegistryHelper.register(eventBus);
    }
}