package com.lubiekakao1212.common.client.renderer;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedQuad;

import java.util.List;

import static com.lubiekakao1212.common.main.block.States.*;

public interface IPipeRenderer {

//    default int stateToIndex(BlockState state) {
//        int result = state.get(NORTH) ? 1 : 0;
//        result |= state.get(SOUTH) ? 2 : 0;
//        result |= state.get(EAST) ? 4 : 0;
//        result |= state.get(WEST) ? 8 : 0;
//        result |= state.get(UP) ? 16 : 0;
//        result |= state.get(DOWN) ? 32 : 0;
//        return result;
//    }

    int getModelCount();

    int getModelIndex(BlockState state);

    List<BakedQuad> makeQuads(BlockState state);
}
