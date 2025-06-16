package com.lubiekakao1212.common.main.block;

import com.lubiekakao1212.common.main.FancyPipes;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

import static com.lubiekakao1212.common.main.block.States.*;

public class PipeBlock extends Block {

    public PipeBlock(Settings settings) {
        super(settings);
    }

    /**
     * {@return the block's render type (invisible, animated, model)}
     *
     * @param state
     * @apiNote {@link BlockWithEntity} overrides this to return {@link BlockRenderType#INVISIBLE};
     * therefore, custom blocks extending that class must override it again to render the block.
     * @deprecated Consider calling {@link AbstractBlockState#getRenderType} instead. See <a href="#deprecated-methods">why these methods are deprecated</a>.
     */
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
    public @Nullable BlockState getPlacementState(ItemPlacementContext ctx) {
        return super.getPlacementState(ctx);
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
}
