package com.geckolib.example.examplemod.platform;

import com.geckolib.example.examplemod.registry.RegistryEntry;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/// Generic interface for each platform to extend, for platform-agnostic code, specifically for client-side code
public interface ClientPlatformHelper {
    <T extends Entity> void registerEntityRenderer(RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> renderProvider);
    <T extends BlockEntity, R extends BlockEntityRenderState> void registerBlockEntityRenderer(RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T, R> renderProvider);
}
