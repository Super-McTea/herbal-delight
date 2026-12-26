package net.supermctea.herbaldelight.services;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.services.IRegistryHelper;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.Collection;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class FabricRegistryHelper implements IRegistryHelper {

    @Override
    public <T extends Block> RegistryHandle<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block) {
        ResourceKey<Block> key = IRegistryHelper.blockKey(name);
        ResourceLocation id = key.location();
        T registered = Registry.register(BuiltInRegistries.BLOCK, id, block.apply(BlockBehaviour.Properties.of()));
        return new RegistryHandle<T>() {
            @Override
            public ResourceLocation id() {
                return id;
            }

            @Override
            public T get() {
                return registered;
            }
        };
    }

    @Override
    public <T extends BlockItem> RegistryHandle<T> registerBlockItem(String name, RegistryHandle<? extends Block> block, BiFunction<Block, Item.Properties, T> item) {
        return registerItem(name, properties -> item.apply(block.get(), properties));
    }

    @Override
    public <T extends Item> RegistryHandle<T> registerItem(String name, Function<Item.Properties, T> item) {
        ResourceKey<Item> key = IRegistryHelper.itemKey(name);
        ResourceLocation id = key.location();
        T registered = Registry.register(BuiltInRegistries.ITEM, id, item.apply(new Item.Properties()));

        return new RegistryHandle<>() {
            @Override
            public ResourceLocation id() {
                return id;
            }

            @Override
            public T get() {
                return registered;
            }
        };
    }

    @Override
    public int registerFlammableBlock(Supplier<? extends Block> block, int encouragement, int flammability) {
        FlammableBlockRegistry.getDefaultInstance().add(block.get(), encouragement, flammability);
        return 1;
    }

    @Override
    public int registerCompostableItem(Supplier<? extends Item> item, float value) {
        CompostingChanceRegistry.INSTANCE.add(item.get(), value);
        return 1;
    }

    @Override
    public RegistryHandle<CreativeModeTab> registerCreativeTab(String name, String translationKey, Supplier<ItemStack> icon, Consumer<CreativeTabOutput> entries) {
        ResourceLocation id = Constants.id(name);
        CreativeModeTab registered = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id,
                FabricItemGroup.builder()
                        .title(Component.translatable(translationKey))
                        .icon(icon)
                        .displayItems((emp, output) -> entries.accept(output::accept))
                        .build());
        return new RegistryHandle<>() {
            @Override
            public ResourceLocation id() {
                return id;
            }

            @Override
            public CreativeModeTab get() {
                return registered;
            }
        };
    }

    @Override
    public void registerLootModifier(ResourceLocation customTable) {
        ResourceKey<LootTable> customTableKey = ResourceKey.create(Registries.LOOT_TABLE, customTable);

        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) {
                return;
            }

            ResourceLocation targetTable = ResourceLocation.fromNamespaceAndPath(
                    Constants.MOD_ID,
                    "put_into_base_game/" + key.location().getPath()
            );

            if (customTable.equals(targetTable)) {
                Constants.LOG.info(targetTable.toString());
                tableBuilder.withPool(
                        LootPool.lootPool()
                                .add(NestedLootTable.lootTableReference(customTableKey))
                );
            }
        });

//        LootTableEvents.MODIFY.register(((resourceManager, lootDataManager, resourceLocation, tableBuilder, lootTableSource) -> {
//            ResourceLocation targetTable = new ResourceLocation(Constants.MOD_ID, "put_into_base_game/" + resourceLocation.getPath());
//
//            if (customTable.equals(targetTable)) {
//                Constants.LOG.info(targetTable.toString());
//                tableBuilder.withPool(
//                        LootPool.lootPool()
//                                .add(LootTableReference.lootTableReference(customTable)));
//            }
//        }));
    }
}
