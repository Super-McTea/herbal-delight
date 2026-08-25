package net.supermctea.herbaldelight.services;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.supermctea.herbaldelight.platform.services.IRegistryHelper;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

import java.util.function.Function;

public class FabricRegistryHelper implements IRegistryHelper {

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
}
