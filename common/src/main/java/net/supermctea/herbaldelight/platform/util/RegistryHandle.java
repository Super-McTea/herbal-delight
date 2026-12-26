package net.supermctea.herbaldelight.platform.util;

import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public interface RegistryHandle<T> extends Supplier<T> {
    ResourceLocation id();
}
