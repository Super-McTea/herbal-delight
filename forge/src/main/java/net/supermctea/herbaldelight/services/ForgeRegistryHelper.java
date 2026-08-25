package net.supermctea.herbaldelight.services;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.services.IRegistryHelper;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.function.Function;

public class ForgeRegistryHelper implements IRegistryHelper {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Constants.MOD_ID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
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
}
