package net.supermctea.herbaldelight.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.item.ModItems;
import net.supermctea.herbaldelight.platform.Services;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.Map;
import java.util.Objects;

public final class ModCreativeTabs {
    public static final RegistryHandle<CreativeModeTab> TEA_TAB =
            Services.REGISTRY.registerCreativeTab("tea_tab", "itemGroup.herbaldelight.tea_tab", () -> new ItemStack(ModItems.GREEN_TEA_CUP.get()),
                    output -> BuiltInRegistries.ITEM.stream()
                            .filter(item -> Objects.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace(), Constants.MOD_ID))
                            .forEachOrdered(output::accept));
    public static void load() {
        Constants.LOG.info("Loaded Creative Tabs for Herbal Delight!");
    }
}
