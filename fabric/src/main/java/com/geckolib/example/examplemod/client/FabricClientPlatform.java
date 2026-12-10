package com.geckolib.example.examplemod.client;

import com.geckolib.example.examplemod.platform.ClientPlatformHelper;
import com.geckolib.example.examplemod.registry.RegistryEntry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/// Fabric [SPI](https://docs.oracle.com/javase/tutorial/sound/SPI-intro.html) implementation for [ClientPlatformHelper]
public class FabricClientPlatform implements ClientPlatformHelper {
    @Override
    public <T extends Entity> void registerEntityRenderer(RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> renderProvider) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, entityType.identifier(), renderProvider);
    }

    @Override
    public <T extends BlockEntity, R extends BlockEntityRenderState> void registerBlockEntityRenderer(RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T, R> renderProvider) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, blockEntityType.identifier(), renderProvider);
    }
}
