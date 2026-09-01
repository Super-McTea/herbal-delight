package net.supermctea.herbaldelight.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.block.ModBlocks;
import net.supermctea.herbaldelight.item.ModItems;
import net.supermctea.herbaldelight.platform.Services;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.Map;
import java.util.Objects;

public final class ModCreativeTabs {
    public static final RegistryHandle<CreativeModeTab> TEA_TAB =
            Services.REGISTRY.registerCreativeTab("tea_tab", "itemGroup.herbaldelight.tea_tab", () -> new ItemStack(ModItems.GREEN_TEA_CUP.get()),
                    output -> {
                        output.accept(ModItems.SMART_SPECS.get());
                        // Food Items
                        output.accept(ModItems.GREEN_TEA_CUP.get());
                        output.accept(ModItems.BLACK_TEA_CUP.get());
                        output.accept(ModItems.HIBISCUS_TEA_CUP.get());

                        // Crop Seeds
                        output.accept(ModItems.GREEN_TEA_SEEDS.get());
                        output.accept(ModItems.BLACK_TEA_SEEDS.get());
                        output.accept(ModItems.HIBISCUS_TEA_SEEDS.get());

                        // Raw Leaves (from crop)
                        output.accept(ModItems.GREEN_TEA_LEAF.get());
                        output.accept(ModItems.BLACK_TEA_LEAF.get());
                        output.accept(ModItems.HIBISCUS_TEA_LEAF.get());

                        // Dried Leaves
                        output.accept(ModItems.DRIED_GREEN_TEA_LEAF.get());
                        output.accept(ModItems.DRIED_BLACK_TEA_LEAF.get());
                        output.accept(ModItems.DRIED_HIBISCUS_TEA_LEAF.get());

                        // Raw Leaf Blocks
                        output.accept(ModBlocks.GREEN_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.BLACK_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.HIBISCUS_TEA_BLOCK.item().get());

                        // Dried Leaf Blocks (to bake)
                        output.accept(ModBlocks.DRIED_GREEN_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.DRIED_BLACK_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.DRIED_HIBISCUS_TEA_BLOCK.item().get());

                        // Baked Leaf Blocks
                        output.accept(ModBlocks.BAKED_GREEN_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.BAKED_GREEN_TEA_STAIRS.item().get());
                        output.accept(ModBlocks.BAKED_GREEN_TEA_SLAB.item().get());

                        output.accept(ModBlocks.BAKED_BLACK_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.BAKED_BLACK_TEA_STAIRS.item().get());
                        output.accept(ModBlocks.BAKED_BLACK_TEA_SLAB.item().get());

                        output.accept(ModBlocks.BAKED_HIBISCUS_TEA_BLOCK.item().get());
                        output.accept(ModBlocks.BAKED_HIBISCUS_TEA_STAIRS.item().get());
                        output.accept(ModBlocks.BAKED_HIBISCUS_TEA_SLAB.item().get());

                        output.accept(ModBlocks.BAKED_GREEN_TEA_BRICKS.item().get());
                        output.accept(ModBlocks.BAKED_GREEN_TEA_BRICK_STAIRS.item().get());
                        output.accept(ModBlocks.BAKED_GREEN_TEA_BRICK_SLAB.item().get());

                        output.accept(ModBlocks.BAKED_BLACK_TEA_BRICKS.item().get());
                        output.accept(ModBlocks.BAKED_BLACK_TEA_BRICK_STAIRS.item().get());
                        output.accept(ModBlocks.BAKED_BLACK_TEA_BRICK_SLAB.item().get());

                        output.accept(ModBlocks.BAKED_HIBISCUS_TEA_BRICKS.item().get());
                        output.accept(ModBlocks.BAKED_HIBISCUS_TEA_BRICK_STAIRS.item().get());
                        output.accept(ModBlocks.BAKED_HIBISCUS_TEA_BRICK_SLAB.item().get());
                    });
    public static void load() {
        Constants.LOG.info("Loaded Creative Tabs for Herbal Delight!");
    }
}
