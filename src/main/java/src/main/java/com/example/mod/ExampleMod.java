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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
    public static final String MOD_ID = "examplemod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item CUSTOM_SWORD = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "custom_sword"),
            new SwordItem(ToolMaterials.DIAMOND, 5, -2.4F, new Item.Settings())
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Custom Sword Mod for Minecraft 1.21.1");

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> {
            content.add(CUSTOM_SWORD);
        });
    }
}