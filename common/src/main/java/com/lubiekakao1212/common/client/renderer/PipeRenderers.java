package com.lubiekakao1212.common.client.renderer;

import net.minecraft.block.Block;

import java.util.HashMap;
import java.util.Map;

public class PipeRenderers {

    private static final Map<Block, IPipeRenderer> renderers = new HashMap<>();

    public static void register(Block block, IPipeRenderer renderer) {
        renderers.put(block, renderer);
    }

    public static IPipeRenderer getRenderer(Block block) {
        return renderers.get(block);
    }


}
