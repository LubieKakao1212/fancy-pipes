package com.lubiekakao1212.fabric.client;

import com.lubiekakao1212.common.main.block.PipeBlock;
import com.lubiekakao1212.common.main.block.PipeBlocks;
import com.lubiekakao1212.fabric.client.model.PipesModelLoadPlugin;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.minecraft.client.render.RenderLayer;

public final class FancyPipesFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PreparableModelLoadingPlugin.register(new PipesModelLoadPlugin.DataLoader(), new PipesModelLoadPlugin());

        BlockRenderLayerMap.INSTANCE.putBlock(PipeBlocks.GENERIC_PIPE_BLOCK, RenderLayer.getTranslucent());
    }
}
