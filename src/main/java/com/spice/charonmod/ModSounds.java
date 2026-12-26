package com.spice.charonmod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final Identifier VAPE_PUFF_ID = Identifier.fromNamespaceAndPath(CharonMod.MOD_ID, "vape_puff");
    public static final SoundEvent VAPE_PUFF = SoundEvent.createVariableRangeEvent(VAPE_PUFF_ID);

    public static void registerSounds() {
        Registry.register(BuiltInRegistries.SOUND_EVENT, VAPE_PUFF_ID, VAPE_PUFF);
    }
}
