package net.supermctea.herbaldelight.block;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.Services;
import net.supermctea.herbaldelight.platform.util.BlockItemRegistryHandle;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
    public static void load() {
        Constants.LOG.info("Loaded Herbal Delight blocks!");
    }

    // Raw Leaf Blocks
    public static final BlockItemRegistryHandle<Block> GREEN_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("green_tea_block",
            properties -> new Block(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).mapColor(MapColor.WARPED_STEM)));
    public static final int GTB_FLAME = Services.REGISTRY.registerFlammableBlock(() -> GREEN_TEA_BLOCK.block().get(), 30, 20);

    public static final BlockItemRegistryHandle<Block> BLACK_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("black_tea_block",
            properties -> new Block(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).mapColor(MapColor.TERRACOTTA_GRAY)));
    public static final int BTB_FLAME = Services.REGISTRY.registerFlammableBlock(() -> BLACK_TEA_BLOCK.block().get(), 30, 20);
    public static final BlockItemRegistryHandle<Block> HIBISCUS_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("hibiscus_tea_block",
            properties -> new Block(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).mapColor(MapColor.COLOR_RED)));
    public static final int HTB_FLAME = Services.REGISTRY.registerFlammableBlock(() -> HIBISCUS_TEA_BLOCK.block().get(), 30, 20);

    // Dried Leaf Blocks (decoration mostly)
    public static final BlockItemRegistryHandle<Block> DRIED_GREEN_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("dried_green_tea_block",
            properties -> new HayBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).mapColor(MapColor.GRASS)));
    public static final int DGTB_FLAME = Services.REGISTRY.registerFlammableBlock(() -> DRIED_GREEN_TEA_BLOCK.block().get(), 60, 40);
    public static final BlockItemRegistryHandle<Block> DRIED_BLACK_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("dried_black_tea_block",
            properties -> new HayBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).mapColor(MapColor.PLANT)));
    public static final int DBTB_FLAME = Services.REGISTRY.registerFlammableBlock(() -> DRIED_BLACK_TEA_BLOCK.block().get(), 60, 40);
    public static final BlockItemRegistryHandle<Block> DRIED_HIBISCUS_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("dried_hibiscus_tea_block",
            properties -> new HayBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).mapColor(MapColor.TERRACOTTA_RED)));
    public static final int DHTB_FLAME = Services.REGISTRY.registerFlammableBlock(() -> DRIED_HIBISCUS_TEA_BLOCK.block().get(), 60, 40);

    // Baked Leaf Blocks
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("baked_green_tea_block",
            properties -> new Block(BlockBehaviour.Properties.copy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.WARPED_NYLIUM)));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("baked_black_tea_block",
            properties -> new Block(BlockBehaviour.Properties.copy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.COLOR_BLACK)));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BLOCK = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_block",
            properties -> new Block(BlockBehaviour.Properties.copy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.CRIMSON_HYPHAE)));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_SLAB = Services.REGISTRY.registerBlockWithItem("baked_green_tea_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.copy(BAKED_GREEN_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_SLAB = Services.REGISTRY.registerBlockWithItem("baked_black_tea_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.copy(BAKED_BLACK_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_SLAB = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.copy(BAKED_HIBISCUS_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_green_tea_stairs",
            properties -> new ModStairBlock(() -> BAKED_GREEN_TEA_BLOCK.block().get().defaultBlockState(), BlockBehaviour.Properties.copy(BAKED_GREEN_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_black_tea_stairs",
            properties -> new ModStairBlock(() -> BAKED_BLACK_TEA_BLOCK.block().get().defaultBlockState(), BlockBehaviour.Properties.copy(BAKED_BLACK_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_stairs",
            properties -> new ModStairBlock(() -> BAKED_HIBISCUS_TEA_BLOCK.block().get().defaultBlockState(), BlockBehaviour.Properties.copy(BAKED_HIBISCUS_TEA_BLOCK.block().get())));

    // Baked Bricks
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BRICKS = Services.REGISTRY.registerBlockWithItem("baked_green_tea_bricks",
            properties -> new Block(BlockBehaviour.Properties.copy(BAKED_GREEN_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BRICKS = Services.REGISTRY.registerBlockWithItem("baked_black_tea_bricks",
            properties -> new Block(BlockBehaviour.Properties.copy(BAKED_BLACK_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BRICKS = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_bricks",
            properties -> new Block(BlockBehaviour.Properties.copy(BAKED_HIBISCUS_TEA_BLOCK.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BRICK_SLAB = Services.REGISTRY.registerBlockWithItem("baked_green_tea_brick_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.copy(BAKED_GREEN_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BRICK_SLAB = Services.REGISTRY.registerBlockWithItem("baked_black_tea_brick_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.copy(BAKED_BLACK_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BRICK_SLAB = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_brick_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.copy(BAKED_HIBISCUS_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_GREEN_TEA_BRICK_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_green_tea_brick_stairs",
            properties -> new ModStairBlock(() -> BAKED_GREEN_TEA_BRICKS.block().get().defaultBlockState(), BlockBehaviour.Properties.copy(BAKED_GREEN_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_BLACK_TEA_BRICK_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_black_tea_brick_stairs",
            properties -> new ModStairBlock(() -> BAKED_BLACK_TEA_BRICKS.block().get().defaultBlockState(), BlockBehaviour.Properties.copy(BAKED_BLACK_TEA_BRICKS.block().get())));
    public static final BlockItemRegistryHandle<Block> BAKED_HIBISCUS_TEA_BRICK_STAIRS = Services.REGISTRY.registerBlockWithItem("baked_hibiscus_tea_brick_stairs",
            properties -> new ModStairBlock(() -> BAKED_HIBISCUS_TEA_BRICKS.block().get().defaultBlockState(), BlockBehaviour.Properties.copy(BAKED_HIBISCUS_TEA_BRICKS.block().get())));
//
//    // Crops
//    public static final Block GREEN_TEA_CROP = Registry.register(Registries.BLOCK, new Identifier(HerbalDelight.MOD_ID, "green_tea_crop"),
//            properties -> new GreenTeaCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT)));
//    public static final Block BLACK_TEA_CROP = Registry.register(Registries.BLOCK, new Identifier(HerbalDelight.MOD_ID, "black_tea_crop"),
//            properties -> new BlackTeaCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT)));
//    public static final Block HIBISCUS_TEA_CROP = Registry.register(Registries.BLOCK, new Identifier(HerbalDelight.MOD_ID, "hibiscus_tea_crop"),
//            properties -> new HibiscusTeaCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT)));
}
