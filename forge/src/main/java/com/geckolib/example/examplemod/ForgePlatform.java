package com.geckolib.example.examplemod;

import com.geckolib.example.examplemod.platform.PlatformHelper;
import com.geckolib.example.examplemod.registry.RegistryEntry;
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
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;
import java.util.function.Supplier;

/// Forge [SPI](https://docs.oracle.com/javase/tutorial/sound/SPI-intro.html) implementation for [PlatformHelper]
public final class ForgePlatform implements PlatformHelper {
    @Override
    public <T extends Item> RegistryEntry<T> registerItem(String id, Supplier<T> item) {
        return fromRegistryObject(ModMain.ITEM_REGISTRY.register(id, item));
    }

    @Override
    public <T extends Entity> RegistryEntry<EntityType<T>> registerEntity(String id, Supplier<EntityType<T>> entityType) {
        return fromRegistryObject(ModMain.ENTITY_REGISTRY.register(id, entityType));
    }

    @Override
    public <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> registerBlockEntity(String id, Supplier<BlockEntityType<T>> blockEntityType) {
        return fromRegistryObject(ModMain.BLOCK_ENTITY_REGISTRY.register(id, blockEntityType));
    }

    @Override
    public <T extends Block> RegistryEntry<T> registerBlock(String id, Function<BlockBehaviour.Properties, T> block) {
        return fromRegistryObject(ModMain.BLOCK_REGISTRY.register(id, () -> block.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ModConstants.MODID, id))))));
    }

    @Override
    public <T extends SoundEvent> RegistryEntry<T> registerSound(String id, Supplier<T> sound) {
        return fromRegistryObject(ModMain.SOUND_EVENT_REGISTRY.register(id, sound));
    }

    @Override
    public <T extends CreativeModeTab> RegistryEntry<T> registerCreativeModeTab(String id, Supplier<T> tab) {
        return fromRegistryObject(ModMain.CREATIVE_TAB_REGISTRY.register(id, tab));
    }

    @Override
    public CreativeModeTab.Builder newCreativeTabBuilder() {
        return CreativeModeTab.builder();
    }

    /// Create a [RegistryEntry] from the given [RegistryObject] for multiloader support
    private static <T> RegistryEntry<T> fromRegistryObject(RegistryObject<T> registryObject) {
        return RegistryEntry.from(registryObject.getKey(), registryObject);
    }
}
