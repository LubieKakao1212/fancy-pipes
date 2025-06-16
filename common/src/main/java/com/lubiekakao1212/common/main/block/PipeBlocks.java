package com.lubiekakao1212.common.main.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.piston.PistonBehavior;

public class PipeBlocks {

    public static final Block GENERIC_PIPE_BLOCK = new PipeBlock(AbstractBlock.Settings.create()
            .solidBlock((state, world, pos) -> false)
            .pistonBehavior(PistonBehavior.IGNORE)
            .nonOpaque());
}
