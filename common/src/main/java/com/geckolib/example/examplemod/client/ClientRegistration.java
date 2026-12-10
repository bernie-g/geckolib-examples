package com.geckolib.example.examplemod.client;

import com.geckolib.example.examplemod.ModClientConstants;
import com.geckolib.example.examplemod.client.renderer.block.FertilizerBlockRenderer;
import com.geckolib.example.examplemod.client.renderer.block.GeckoHabitatBlockRenderer;
import com.geckolib.example.examplemod.client.renderer.entity.*;
import com.geckolib.example.examplemod.registry.BlockEntityRegistry;
import com.geckolib.example.examplemod.registry.EntityRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;

/// Platform-agnostic client registration
public final class ClientRegistration {
    /// Register [EntityRenderers][EntityRenderer] and [BlockEntityRenderers][BlockEntityRenderer]
    public static void registerRenderers() {
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.BAT, BatRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.BIKE, BikeRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.RACE_CAR, RaceCarRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.PARASITE, ParasiteRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.COOL_KID, CoolKidRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.MUTANT_ZOMBIE, MutantZombieRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.GREMLIN, GremlinRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(EntityRegistry.FAKE_GLASS, FakeGlassRenderer::new);

        //ModClientConstants.CLIENT_PLATFORM.registerEntityRenderer(RegistryEntry.from(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.withDefaultNamespace("creeper")), EntityTypes.CREEPER), ReplacedCreeperRenderer::new);

        ModClientConstants.CLIENT_PLATFORM.registerBlockEntityRenderer(BlockEntityRegistry.GECKO_HABITAT, GeckoHabitatBlockRenderer::new);
        ModClientConstants.CLIENT_PLATFORM.registerBlockEntityRenderer(BlockEntityRegistry.FERTILIZER_BLOCK, FertilizerBlockRenderer::new);
    }
}
