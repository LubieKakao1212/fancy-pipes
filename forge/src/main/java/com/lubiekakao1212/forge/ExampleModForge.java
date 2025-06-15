package com.lubiekakao1212.forge;

import net.minecraftforge.fml.common.Mod;

import com.lubiekakao1212.common.main.FancyPipes;

@Mod(FancyPipes.MOD_ID_FORGE)
public final class ExampleModForge {
    public ExampleModForge() {
        FancyPipes.init();
    }
}
