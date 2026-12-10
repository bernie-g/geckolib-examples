package com.geckolib.example.examplemod;

import com.geckolib.example.examplemod.platform.ClientPlatformHelper;

import java.util.ServiceLoader;

/// Mod client constants class.
///
/// All the mod's shared static instances for the client side are stored here
public final class ModClientConstants {
    public static final ClientPlatformHelper CLIENT_PLATFORM = ServiceLoader.load(ClientPlatformHelper.class).findFirst().get();

    public static void init() {}
}
