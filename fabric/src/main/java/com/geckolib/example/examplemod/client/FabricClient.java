package com.geckolib.example.examplemod.client;

import net.fabricmc.api.ClientModInitializer;

/// Initializer class for Fabric-specific client setup tasks
public final class FabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientRegistration.registerRenderers();
    }
}
