package net.supermctea.herbaldelight.services;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.services.IRegistryHelper;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class ForgeRegistryHelper implements IRegistryHelper {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Constants.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Constants.MOD_ID);
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID);
    private static final List<FlammableEntry> FLAMMABLE_BLOCKS = new ArrayList<>();
    private record FlammableEntry(Supplier<? extends Block> block, int encouragement, int flammability) {}
    private static final List<CompostableEntry> COMPOSTABLE_BLOCKS = new ArrayList<>();
    private record CompostableEntry(Supplier<? extends Item> item, float value) {}

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);

        eventBus.addListener((FMLCommonSetupEvent event) -> {
           event.enqueueWork(() -> {

               FireBlock fireBlock = (FireBlock) Blocks.FIRE;

               for (FlammableEntry entry : FLAMMABLE_BLOCKS) {
                   fireBlock.setFlammable(entry.block().get(), entry.encouragement(), entry.flammability());
               }
               FLAMMABLE_BLOCKS.clear();

               for (CompostableEntry entry : COMPOSTABLE_BLOCKS) {
                   ComposterBlock.COMPOSTABLES.put(entry.item().get(), entry.value());
               }
               COMPOSTABLE_BLOCKS.clear();
           });
        });
    }

    @Override
    public <T extends Block> RegistryHandle<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block) {
        ResourceLocation id = Constants.id(name);
        RegistryObject<T> deferredBlock = BLOCKS.register(name, () -> block.apply(BlockBehaviour.Properties.of()));
        return new RegistryHandle<>() {
            @Override
            public ResourceLocation id() {
                return id;
            }

            @Override
            public T get() {
                return deferredBlock.get();
            }
        };
    }

    @Override
    public <T extends BlockItem> RegistryHandle<T> registerBlockItem(String name, RegistryHandle<? extends Block> block, BiFunction<Block, Item.Properties, T> item) {
        return registerItem(name, properties -> item.apply(block.get(), properties));
    }

    @Override
    public <T extends Item> RegistryHandle<T> registerItem(String name, Function<Item.Properties, T> item) {
        ResourceLocation id = Constants.id(name);
        RegistryObject<T> deferredItem = ITEMS.register(name, () -> item.apply(new Item.Properties()));
        return new RegistryHandle<>() {
            @Override
            public ResourceLocation id() {
                return id;
            }

            @Override
            public T get() {
                return deferredItem.get();
            }
        };
    }

    @Override
    public int registerFlammableBlock(Supplier<? extends Block> block, int encouragement, int flammability) {
        FLAMMABLE_BLOCKS.add(new FlammableEntry(block, encouragement, flammability));
        return 1;
    }

    @Override
    public int registerCompostableItem(Supplier<? extends Item> item, float value) {
        COMPOSTABLE_BLOCKS.add(new CompostableEntry(item, value));
        return 1;
    }

    @Override
    public RegistryHandle<CreativeModeTab> registerCreativeTab(String name, String translationKey, Supplier<ItemStack> icon, Consumer<CreativeTabOutput> entries) {
        ResourceLocation id = Constants.id(name);
        RegistryObject<CreativeModeTab> deferredCreativeModeTab = CREATIVE_MODE_TABS.register(name,
                () -> CreativeModeTab.builder()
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
                return deferredCreativeModeTab.get();
            }
        };
    }

    @Override
    public void registerLootModifier(ResourceLocation customTable) {
        return;
    }
}
