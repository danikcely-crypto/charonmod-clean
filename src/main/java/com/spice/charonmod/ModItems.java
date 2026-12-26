package com.spice.charonmod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final ResourceKey<Item> CHARON_BABY_KEY = ResourceKey.create(
        Registries.ITEM, Identifier.fromNamespaceAndPath(CharonMod.MOD_ID, "charon_baby")
    );

    public static final Item CHARON_BABY = Registry.register(
        BuiltInRegistries.ITEM,
        CHARON_BABY_KEY,
        new CharonBabyItem(new Item.Properties().setId(CHARON_BABY_KEY).durability(500))
    );

    public static void registerItems() {
    }
}
