package com.lubiekakao1212.fabric.main.init;

import com.lubiekakao1212.common.main.FancyPipes;
import com.lubiekakao1212.common.main.block.PipeBlocks;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class FabricBlocks {

    public static void init() {
        register(PipeBlocks.GENERIC_PIPE_BLOCK, "generic-pipe", true);
    }

    private static void register(Block block, String name, boolean withItem) {
        if(withItem) {
            Registry.register(Registries.ITEM, keyOfItem(name), new BlockItem(block, new Item.Settings()));
        }
        Registry.register(Registries.BLOCK, keyOfBlock(name), block);
    }

    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(FancyPipes.MOD_ID, name));
    }

    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FancyPipes.MOD_ID, name));
    }

}
