package com.spice.charonmod;

import net.fabricmc.api.ModInitializer;

public class CharonMod implements ModInitializer {
    public static final String MOD_ID = "charonmod";

    @Override
    public void onInitialize() {
        ModSounds.registerSounds();
        ModItems.registerItems();
    }
}
