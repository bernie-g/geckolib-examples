package com.geckolib.example.examplemod.client;

import com.geckolib.example.examplemod.ModConstants;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;

/// Initializer class for Forge-specific client setup tasks
@Mod.EventBusSubscriber(modid = ModConstants.MODID, value = Dist.CLIENT)
public final class ForgeClient {
    public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS_REGISTRY = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, ModConstants.MODID);
    public static final DeferredRegister<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERERS_REGISTRY = DeferredRegister.create(ClientRegistries.BLOCK_ENTITY_RENDERER, ModConstants.MODID);

    public static void init(BusGroup busGroup) {
        ENTITY_RENDERERS_REGISTRY.register(busGroup);
        BLOCK_ENTITY_RENDERERS_REGISTRY.register(busGroup);
        ClientRegistration.registerRenderers();
    }
}
