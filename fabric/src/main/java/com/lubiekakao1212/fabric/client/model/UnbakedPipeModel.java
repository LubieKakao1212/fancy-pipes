package com.lubiekakao1212.fabric.client.model;

import com.lubiekakao1212.common.client.model.PipeModel;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.Baker;
import net.minecraft.client.render.model.ModelBakeSettings;
import net.minecraft.client.render.model.UnbakedModel;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class UnbakedPipeModel implements UnbakedModel {

    private SpriteIdentifier coreTexture;
    private List<SpriteIdentifier> textures;

    public UnbakedPipeModel(SpriteIdentifier coreTexture, List<SpriteIdentifier> textures) {
        this.coreTexture = coreTexture;
        this.textures = textures;
    }

    @Override
    public Collection<Identifier> getModelDependencies() {
        return List.of(new Identifier("block"));
    }

    @Override
    public void setParents(Function<Identifier, UnbakedModel> modelLoader) {

    }

    @Override
    public @Nullable BakedModel bake(Baker baker, Function<SpriteIdentifier, Sprite> textureGetter, ModelBakeSettings rotationContainer, Identifier modelId) {
        return new PipeModel(textures.stream().map(textureGetter).toList(), textureGetter.apply(coreTexture));
    }
}
