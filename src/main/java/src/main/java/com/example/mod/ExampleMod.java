package com.example.mod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ExampleMod implements ModInitializer {
    public static final String MOD_ID = "examplemod";

    public static final Item CUSTOM_SWORD = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "custom_sword"),
            new SwordItem(ToolMaterials.DIAMOND, 5, -2.4f, new Item.Settings())
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesItemGroups(ItemGroups.COMBAT, entries -> entries.add(CUSTOM_SWORD));
    }
}