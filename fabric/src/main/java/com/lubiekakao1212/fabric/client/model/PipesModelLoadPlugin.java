package com.lubiekakao1212.fabric.client.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.resource.JsonDataLoader;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.JsonSerializing;
import net.minecraft.util.Pair;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

public class PipesModelLoadPlugin implements PreparableModelLoadingPlugin<PipesModelLoadPlugin.RawPipeModels> {

    private static final ResourceFinder FINDER = ResourceFinder.json("models/pipe");

    /**
     * Called towards the beginning of the model loading process, every time resource are (re)loaded.
     * Use the context object to extend model loading as desired.
     *
     * @param data          The data loaded by the {@link DataLoader}.
     * @param pluginContext The context that can be used to extend model loading.
     */
    @Override
    public void onInitializeModelLoader(RawPipeModels data, ModelLoadingPlugin.Context pluginContext) {
        pluginContext.addModels(data.models.keySet());
        pluginContext.resolveModel().register(context -> {
            var id = context.id();
            if(id.getPath().startsWith("pipe/")) {
                var raw = data.models.get(id);
                return new UnbakedPipeModel(raw.coreSprite, raw.sprites);
            }
            return null;
        });
    }

    public static class DataLoader implements PreparableModelLoadingPlugin.DataLoader<PipesModelLoadPlugin.RawPipeModels> {

        private static final Gson gson = new GsonBuilder().create();

        @Override
        public CompletableFuture<RawPipeModels> load(ResourceManager resourceManager, Executor executor) {
            return CompletableFuture.supplyAsync(() -> {
                var resources = FINDER.findResources(resourceManager);
                var result = new RawPipeModels();
                result.models = resources.entrySet().stream().map(entry -> {
                    try(var reader = entry.getValue().getReader()) {
                        var json = JsonHelper.deserialize(gson, reader, JsonObject.class);

                        var core = new Identifier(JsonHelper.getString(json, "core"));
                        var variants = JsonHelper.getArray(json, "variants").asList();

                        var rawModel = new RawPipeModel();

                        rawModel.coreSprite = new SpriteIdentifier(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE, core);
                        rawModel.sprites = variants.stream().map(
                                idJson -> new SpriteIdentifier(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE, new Identifier(JsonHelper.asString(idJson, "variant")))
                        ).toList();

                        //TODO if needed add "pipe/" else trim extension
                        var id = entry.getKey();
                        var path = id.getPath();
                        return new Pair<>(new Identifier(id.getNamespace(), path.substring("models/".length(), path.length() - ".json".length())), rawModel);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }).collect(Collectors.toMap(Pair::getLeft, Pair::getRight));
                return result;
            }, executor);
        }
    }

    public static class RawPipeModels {
        public Map<Identifier, RawPipeModel> models = new HashMap<>();
    }

    public static class RawPipeModel {
        public List<SpriteIdentifier> sprites = new ArrayList<>();
        public SpriteIdentifier coreSprite;
    }
}
