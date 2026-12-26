package net.supermctea.herbaldelight.block;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.Services;
import net.supermctea.herbaldelight.platform.util.BlockItemRegistryHandle;
import net.minecraft.world.level.material.MapColor;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

public final class ModBlocks {
    public static void load() {
        Constants.LOG.info("Loaded Herbal Delight blocks!");
        // Set Flammable
        Services.REGISTRY.registerFlammableBlock(() -> GREEN_TEA_BLOCK.block().get(), 30, 20);
        Services.REGISTRY.registerFlammableBlock(() -> BLACK_TEA_BLOCK.block().get(), 30, 20);
        Services.REGISTRY.registerFlammableBlock(() -> HIBISCUS_TEA_BLOCK.block().get(), 30, 20);

        Services.REGISTRY.registerFlammableBlock(() -> DRIED_GREEN_TEA_BLOCK.block().get(), 60, 40);
        Services.REGISTRY.registerFlammableBlock(() -> DRIED_BLACK_TEA_BLOCK.block().get(), 60, 40);
        Services.REGISTRY.registerFlammableBlock(() -> DRIED_HIBISCUS_TEA_BLOCK.block().get(), 60, 40);
    }

    // Raw Leaf Blocks
    public static final BlockItemRegistryHandle<Block> GREEN_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("green_tea_block",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.WARPED_STEM)));

    public static final BlockItemRegistryHandle<Block> BLACK_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("black_tea_block",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.TERRACOTTA_GRAY)));
    public static final BlockItemRegistryHandle<Block> HIBISCUS_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("hibiscus_tea_block",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.COLOR_RED)));

    // Dried Leaf Blocks (decoration mostly)
    public static final BlockItemRegistryHandle<Block> DRIED_GREEN_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("dried_green_tea_block",
            properties -> new HayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.GRASS)));
    public static final BlockItemRegistryHandle<Block> DRIED_BLACK_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("dried_black_tea_block",
            properties -> new HayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.PLANT)));
    public static final BlockItemRegistryHandle<Block> DRIED_HIBISCUS_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("dried_hibiscus_tea_block",
            properties -> new HayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.TERRACOTTA_RED)));

    // Baked Leaf Blocks
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("baked_green_tea_block",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.WARPED_NYLIUM)));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("baked_black_tea_block",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.COLOR_BLACK)));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_block",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.CRIMSON_HYPHAE)));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_SLAB = Services.REGISTRY.registerBlockWithItem("baked_green_tea_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BAKED_GREEN_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_SLAB = Services.REGISTRY.registerBlockWithItem("baked_black_tea_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BAKED_BLACK_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_SLAB = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BAKED_HIBISCUS_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_green_tea_stairs",
            properties -> new ModStairBlock(() -> BAKED_GREEN_TEA_BLOCK.block().get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BAKED_GREEN_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_black_tea_stairs",
            properties -> new ModStairBlock(() -> BAKED_BLACK_TEA_BLOCK.block().get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BAKED_BLACK_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_stairs",
            properties -> new ModStairBlock(() -> BAKED_HIBISCUS_TEA_BLOCK.block().get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BAKED_HIBISCUS_TEA_BLOCK.block().get())));

    // Baked Bricks
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BRICKS = Services.REGISTRY.registerBlockWithItem("baked_green_tea_bricks",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(BAKED_GREEN_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BRICKS = Services.REGISTRY.registerBlockWithItem("baked_black_tea_bricks",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(BAKED_BLACK_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BRICKS = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_bricks",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(BAKED_HIBISCUS_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BRICK_SLAB = Services.REGISTRY.registerBlockWithItem("baked_green_tea_brick_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BAKED_GREEN_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BRICK_SLAB = Services.REGISTRY.registerBlockWithItem("baked_black_tea_brick_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BAKED_BLACK_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BRICK_SLAB = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_brick_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BAKED_HIBISCUS_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BRICK_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_green_tea_brick_stairs",
            properties -> new ModStairBlock(() -> BAKED_GREEN_TEA_BRICKS.block().get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BAKED_GREEN_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BRICK_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_black_tea_brick_stairs",
            properties -> new ModStairBlock(() -> BAKED_BLACK_TEA_BRICKS.block().get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BAKED_BLACK_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BRICK_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_brick_stairs",
            properties -> new ModStairBlock(() -> BAKED_HIBISCUS_TEA_BRICKS.block().get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BAKED_HIBISCUS_TEA_BRICKS.block().get())));

    // Crops
    public static final RegistryHandle<Block> GREEN_TEA_CROP = Services.REGISTRY.registerBlock("green_tea_crop",
            properties -> new GreenTeaCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).noOcclusion().noCollission()));
    public static final RegistryHandle<Block> BLACK_TEA_CROP = Services.REGISTRY.registerBlock("black_tea_crop",
            properties -> new BlackTeaCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).noOcclusion().noCollission()));
    public static final RegistryHandle<Block> HIBISCUS_TEA_CROP = Services.REGISTRY.registerBlock("hibiscus_tea_crop",
            properties -> new HibiscusTeaCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).noOcclusion().noCollission()));
}
