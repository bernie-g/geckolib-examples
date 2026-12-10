package com.geckolib.example.examplemod.client;

import com.geckolib.example.examplemod.platform.ClientPlatformHelper;
import com.geckolib.example.examplemod.registry.RegistryEntry;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/// Forge [SPI](https://docs.oracle.com/javase/tutorial/sound/SPI-intro.html) implementation for [ClientPlatformHelper]
public class NeoForgeClientPlatform implements ClientPlatformHelper {
    @Override
    public <T extends Entity> void registerEntityRenderer(RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> renderProvider) {
        NeoForgeClient.ENTITY_RENDERERS_REGISTRY.register(entityType.identifier().getPath(), () -> renderProvider);
    }

    @Override
    public <T extends BlockEntity, R extends BlockEntityRenderState> void registerBlockEntityRenderer(RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T, R> renderProvider) {
        NeoForgeClient.BLOCK_ENTITY_RENDERERS_REGISTRY.register(blockEntityType.identifier().getPath(), () -> renderProvider);
    }
}
