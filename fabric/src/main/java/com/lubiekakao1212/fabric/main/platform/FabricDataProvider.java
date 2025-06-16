package com.lubiekakao1212.fabric.main.platform;

import com.lubiekakao1212.common.main.pipe.PipeAnchorType;
import com.lubiekakao1212.common.main.platform.IPlatformDataProvider;
import com.lubiekakao1212.fabric.main.lookup.ApiLookupPipeAnchor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class FabricDataProvider implements IPlatformDataProvider {

    @Override
    public PipeAnchorType getPipeAnchor(World world, BlockPos pos, Direction direction) {
        return ApiLookupPipeAnchor.SIDED.find(world, pos, direction);
    }

}
