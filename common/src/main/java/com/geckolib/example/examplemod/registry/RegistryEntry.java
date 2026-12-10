package com.geckolib.example.examplemod.registry;

import com.geckolib.example.examplemod.ModConstants;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

/// Individual registered object holder, paired with its [ResourceKey]
public record RegistryEntry<T>(ResourceKey<? super T> key, Supplier<T> instance) implements Supplier<T> {
    /// Get the registered ID of the instance
    public Identifier identifier() {
        return this.key.identifier();
    }

    /// Get the registered instance
    @Override
    public T get() {
        return this.instance.get();
    }

    public static <T> RegistryEntry<T> from(ResourceKey<? super T> resourceKey, Supplier<T> instance) {
        return new RegistryEntry<>(resourceKey, instance);
    }

    public static <T> RegistryEntry<T> from(ResourceKey<? super T> resourceKey, T instance) {
        return from(resourceKey, (Supplier<T>)() -> instance);
    }

    public static <T> RegistryEntry<T> from(Identifier id, Registry<? super T> registry, Supplier<T> instance) {
        return new RegistryEntry<>(ResourceKey.create(registry.key(), id), instance);
    }

    public static <T> RegistryEntry<T> from(Identifier id, Registry<? super T> registry, T instance) {
        return from(id, registry, (Supplier<T>)() -> instance);
    }

    public static <T> RegistryEntry<T> from(String id, Registry<? super T> registry, Supplier<T> instance) {
        return from(ModConstants.id(id), registry, instance);
    }

    public static <T> RegistryEntry<T> from(String id, Registry<? super T> registry, T instance) {
        return from(id, registry, (Supplier<T>)() -> instance);
    }
}
