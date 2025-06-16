package com.lubiekakao1212.fabric.main;

import com.lubiekakao1212.fabric.main.init.FabricBlocks;
import com.lubiekakao1212.fabric.main.platform.FabricDataProvider;
import net.fabricmc.api.ModInitializer;

import com.lubiekakao1212.common.main.FancyPipes;

public final class FancyPipesFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        FancyPipes.init();
        FabricBlocks.init();
        FancyPipes.registerDataProvider(new FabricDataProvider());
    }

}
