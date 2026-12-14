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
    public static final String MOD_ID = "examplesword";

    public static final Item RUBY_SWORD = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "ruby_sword"),
            new SwordItem(ToolMaterials.DIAMOND, 4, -2.4F, new Item.Settings())
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).contentBuilder().add(RUBY_SWORD);
    }
}