package net.supermctea.herbaldelight.platform.services;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.storage.loot.LootPool;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.util.BlockItemRegistryHandle;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public interface IRegistryHelper {
    default <T extends Block> BlockItemRegistryHandle<T> registerBlockWithItem(String name, Function<BlockBehaviour.Properties, T> block) {
        return registerBlockWithItem(name, block, BlockItem::new);
    }
    default <T extends Block> BlockItemRegistryHandle<T> registerBlockWithItem(String name, Function<BlockBehaviour.Properties, T> block, BiFunction<Block, Item.Properties, BlockItem> item) {
        RegistryHandle<T> blockHandle = registerBlock(name, block);
        RegistryHandle<BlockItem> itemHandle = registerBlockItem(name, blockHandle, item);
        return new BlockItemRegistryHandle<>(blockHandle, itemHandle);
    }

    <T extends Block> RegistryHandle<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block);
    <T extends BlockItem> RegistryHandle<T> registerBlockItem(String name, RegistryHandle<? extends Block> block, BiFunction<Block, Item.Properties, T> item);
    <T extends Item> RegistryHandle<T> registerItem(String name, Function<Item.Properties, T> item);

    int registerFlammableBlock(Supplier<? extends Block> block, int encouragement, int flammability);

    int registerCompostableItem(Supplier<? extends Item> item, float value);

    RegistryHandle<CreativeModeTab> registerCreativeTab(String name, String translationKey, Supplier<ItemStack> icon, Consumer<CreativeTabOutput> entries);
    static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, Constants.id(name));
    }
    static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(Registries.ITEM, Constants.id(name));
    }


    void registerLootModifier(ResourceLocation customTable);


    @FunctionalInterface
    interface CreativeTabOutput {
        void accept(ItemLike itemLike);
    }
}
