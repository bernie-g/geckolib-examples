package com.geckolib.example.examplemod;

import com.geckolib.example.examplemod.platform.PlatformHelper;
import com.geckolib.example.examplemod.registry.RegistryEntry;
import net.fabricmc.fabric.impl.creativetab.FabricCreativeModeTabBuilderImpl;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;

/// Fabric [SPI](https://docs.oracle.com/javase/tutorial/sound/SPI-intro.html) implementation for [PlatformHelper]
public final class FabricPlatform implements PlatformHelper {
    @Override
    public <T extends Item> RegistryEntry<T> registerItem(String id, Supplier<T> item) {
        final Identifier identifier = ModConstants.id(id);
        final Registry<? super T> registry = BuiltInRegistries.ITEM;

        return RegistryEntry.from(identifier, registry, Registry.register(registry, identifier, item.get()));
    }

    @Override
    public <T extends Entity> RegistryEntry<EntityType<T>> registerEntity(String id, Supplier<EntityType<T>> entityType) {
        final Identifier identifier = ModConstants.id(id);
        final Registry<EntityType<?>> registry = BuiltInRegistries.ENTITY_TYPE;

        return RegistryEntry.from(id, registry, Registry.register(registry, identifier, entityType.get()));
    }
    @Override
    public <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> registerBlockEntity(String id, Supplier<BlockEntityType<T>> blockEntityType) {
        final Identifier identifier = ModConstants.id(id);
        final Registry<BlockEntityType<?>> registry = BuiltInRegistries.BLOCK_ENTITY_TYPE;

        return RegistryEntry.from(identifier, registry, Registry.register(registry, identifier, blockEntityType.get()));
    }

    @Override
    public <T extends Block> RegistryEntry<T> registerBlock(String id, Function<BlockBehaviour.Properties, T> block) {
        final ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, ModConstants.id(id));

        return RegistryEntry.from(key, Registry.register(BuiltInRegistries.BLOCK, key.identifier(), block.apply(BlockBehaviour.Properties.of().setId(key))));
    }

    @Override
    public <T extends SoundEvent> RegistryEntry<T> registerSound(String id, Supplier<T> sound) {
        final Identifier identifier = ModConstants.id(id);
        final Registry<? super T> registry = BuiltInRegistries.SOUND_EVENT;

        return RegistryEntry.from(identifier, registry, Registry.register(registry, identifier, sound.get()));
    }

    @Override
    public <T extends CreativeModeTab> RegistryEntry<T> registerCreativeModeTab(String id, Supplier<T> tab) {
        final Identifier identifier = ModConstants.id(id);
        final Registry<? super T> registry = BuiltInRegistries.CREATIVE_MODE_TAB;

        return RegistryEntry.from(identifier, registry, Registry.register(registry, identifier, tab.get()));
    }

    @Override
    public CreativeModeTab.Builder newCreativeTabBuilder() {
        return new FabricCreativeModeTabBuilderImpl();
    }
}
