package com.lubiekakao1212.fabric.main.lookup;

import com.lubiekakao1212.common.main.FancyPipes;
import com.lubiekakao1212.common.main.block.PipeBlocks;
import com.lubiekakao1212.common.main.pipe.PipeAnchorType;
import com.lubiekakao1212.common.main.pipe.PipeAnchorTypes;
import net.fabricmc.fabric.api.lookup.v1.block.BlockApiLookup;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

public class ApiLookupPipeAnchor {

    public static final BlockApiLookup<PipeAnchorType, Direction> SIDED = BlockApiLookup.get(new Identifier(FancyPipes.MOD_ID, "pipe-anchor"), PipeAnchorType.class, Direction.class);

    static {
        SIDED.registerForBlocks((world, blockPos, blockState, blockEntity, direction) -> PipeAnchorTypes.PIPE,
                PipeBlocks.GENERIC_PIPE_BLOCK);
        SIDED.registerFallback((world, blockPos, blockState, blockEntity, direction) -> {
            if(ItemStorage.SIDED.find(world, blockPos, direction) != null) {
                return PipeAnchorTypes.INVENTORY;
            }
            return null;
        });
    }

}
