package net.supermctea.herbaldelight.init;

import net.minecraft.resources.ResourceLocation;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.Services;

import java.util.Set;

public class ModLootTableModifiers {
    private static final ResourceLocation TALL_GRASS_ID =
            ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "put_into_base_game/blocks/tall_grass");
    private static final ResourceLocation LARGE_FERN_ID =
            ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "put_into_base_game/blocks/large_fern");

    public static void load() {
        Services.REGISTRY.registerLootModifier(TALL_GRASS_ID);
        Services.REGISTRY.registerLootModifier(LARGE_FERN_ID);
    }
}
