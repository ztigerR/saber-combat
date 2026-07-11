package com.ztigerr.sabercombat.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {
    // public static final ResourceKey<Item> LIGHTSABER_KEY = ResourceKey.create(
    //     Registries.ITEM,
    //     Identifier.parse("sabercombat:lightsaber")
    // );

    public static final ResourceKey<Item> PROTOTYPE_SABER_KEY = ResourceKey.create(
        Registries.ITEM,
        Identifier.parse("saber-combat:prototype_saber")
    );

    public static final Item PROTOTYPE_SABER = registerItem("prototype_saber");

    private static Item registerItem(String name) {
        return Registry.register(
            BuiltInRegistries.ITEM,
            PROTOTYPE_SABER_KEY,
            new LightsaberItem(new Item.Properties().setId(PROTOTYPE_SABER_KEY))
        );
    }

    public static void registerModItems(){}
}
