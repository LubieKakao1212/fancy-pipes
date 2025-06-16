package com.lubiekakao1212.common.main.block;

import com.lubiekakao1212.common.main.FancyPipes;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.apache.commons.lang3.ObjectUtils;
import org.jetbrains.annotations.Nullable;

import static com.lubiekakao1212.common.main.block.States.*;

public class PipeBlock extends Block {

    public PipeBlock(Settings settings) {
        super(settings);
        setDefaultState(getDefaultState()
                .with(NORTH, false)
                .with(SOUTH, false)
                .with(EAST, false)
                .with(WEST, false)
                .with(UP, false)
                .with(DOWN, false)
        );
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(NORTH, SOUTH, EAST, WEST, UP, DOWN);
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return state.with(
                States.fromDirection(direction),
                FancyPipes.getDataProvider()
                        .getPipeAnchor((World) world, neighborPos, direction.getOpposite()) != null
        );
    }

    public int getVariantIndex(BlockState state, Direction direction) {
        return state.get(States.fromDirection(direction)) ? 0 : -1;
    }

    //region shapes
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getShape(state);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getShape(state);
    }

    private VoxelShape getShape(BlockState state) {
        var p0 = 0f;
        var p1 = 1/4f;
        var p2 = 3/4f;
        var p3 = 1f;

        var s0 = VoxelShapes.cuboid(p1, p1, p1, p2, p2, p2);

        //Z - +
        var s1 = state.get(NORTH) ? VoxelShapes.cuboid(p1, p1, p0, p2, p2, p1) : VoxelShapes.empty();
        var s2 = state.get(SOUTH) ? VoxelShapes.cuboid(p1, p1, p2, p2, p2, p3) : VoxelShapes.empty();

        //X + -
        var s3 = state.get(EAST) ? VoxelShapes.cuboid(p2, p1, p1, p3, p2, p2) : VoxelShapes.empty();
        var s4 = state.get(WEST) ? VoxelShapes.cuboid(p0, p1, p1, p1, p2, p2) : VoxelShapes.empty();

        //Y + -
        var s5 = state.get(UP) ? VoxelShapes.cuboid(p1, p2, p1, p2, p3, p2) : VoxelShapes.empty();
        var s6 = state.get(DOWN) ? VoxelShapes.cuboid(p1, p0, p1, p2, p1, p2) : VoxelShapes.empty();

        return VoxelShapes.union(s0, s1, s2, s3, s4, s5, s6);
    }
    //endregion
}
