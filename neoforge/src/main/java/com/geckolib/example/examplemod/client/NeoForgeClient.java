package com.geckolib.example.examplemod.client;

import com.geckolib.example.examplemod.ModConstants;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

/// Initializer class for NeoForge-specific client setup tasks
@Mod(value = ModConstants.MODID, dist = Dist.CLIENT)
public final class NeoForgeClient {
    public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS_REGISTRY = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, ModConstants.MODID);
    public static final DeferredRegister<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERERS_REGISTRY = DeferredRegister.create(ClientRegistries.BLOCK_ENTITY_RENDERER, ModConstants.MODID);

    public NeoForgeClient(IEventBus modBus, ModContainer modContainer) {
        ENTITY_RENDERERS_REGISTRY.register(modBus);
        BLOCK_ENTITY_RENDERERS_REGISTRY.register(modBus);

        ClientRegistration.registerRenderers();
    }
}
