package com.lubiekakao1212.common.main.platform;

import com.lubiekakao1212.common.main.pipe.PipeAnchorType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;

public interface IPlatformDataProvider {

    PipeAnchorType getPipeAnchor(World world, BlockPos pos, Direction direction);

}
