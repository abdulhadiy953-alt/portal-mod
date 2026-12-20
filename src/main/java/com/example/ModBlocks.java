package com.example;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block FLOWSTONE = register("flowstone");

    private static Block register(String name) {
        ResourceKey<Block> blockKey =
            ResourceKey.create(Registries.BLOCK, ExampleMod.id(name));
        Block block = new Block(BlockBehaviour.Properties.of()
            .strength(3.0f, 6.0f)
            .requiresCorrectToolForDrops()
            .setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey =
            ResourceKey.create(Registries.ITEM, ExampleMod.id(name));
        Registry.register(BuiltInRegistries.ITEM, itemKey,
            new BlockItem(block, new Item.Properties()
                .setId(itemKey)
                .useBlockDescriptionPrefix()));
        return block;
    }

    public static void init() {}
}