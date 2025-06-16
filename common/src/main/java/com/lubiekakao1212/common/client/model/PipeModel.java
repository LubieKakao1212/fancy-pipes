package com.lubiekakao1212.common.client.model;

import com.lubiekakao1212.common.main.block.PipeBlock;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.BakedQuadFactory;
import net.minecraft.client.render.model.ModelBakeSettings;
import net.minecraft.client.render.model.json.ModelElementFace;
import net.minecraft.client.render.model.json.ModelElementTexture;
import net.minecraft.client.render.model.json.ModelOverrideList;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class PipeModel implements BakedModel {

    private static final int boxSizeResolution = 1;
    private static final BakedQuadFactory QUAD_FACTORY = new BakedQuadFactory();

    private final List<List<BakedQuad>[]> variants = new ArrayList<>();

    private final List<BakedQuad> core;

    private final List<Sprite> variantsSprites;

    @SuppressWarnings("unchecked")
    public PipeModel(List<Sprite> variantsSprites, Sprite coreSprite) {
        this.variantsSprites = variantsSprites;
        for (Sprite sprite : variantsSprites) {
            var segments = new List[6];
            segments[0] = makeBox(sprite, 4, 4, 0, 12, 12, 4,
                    (byte) 0b111100);
            segments[1] = makeBox(sprite, 4, 4, 12, 12, 12, 16,
                    (byte) 0b111100);
            segments[2] = makeBox(sprite, 12, 4, 4, 16, 12, 12,
                    (byte) 0b110011);
            segments[3] = makeBox(sprite, 0, 4, 4, 4, 12, 12,
                    (byte) 0b110011);
            segments[4] = makeBox(sprite, 4, 12, 4, 12, 16, 12,
                    (byte) 0b001111);
            segments[5] = makeBox(sprite, 4, 0, 4, 12, 4, 12,
                    (byte) 0b001111);
            variants.add(segments);
        }
        core = makeBox(coreSprite, 4, 4, 4, 12, 12, 12, (byte)((1 << 7) - 1));
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction face, Random random) {
        assert state != null;
        if(face != null) {
            return List.of();
        }

        var pipe = (PipeBlock)state.getBlock();

        var result = new ArrayList<BakedQuad>(6 * 4);

        for (var dir : Direction.values()) {
            var idx = pipe.getVariantIndex(state, dir);
            getModelQuads(result, idx, dir);
        }

        return result;
    }

    private void getModelQuads(List<BakedQuad> quads, int variant, Direction dir) {
        var dirIdx = switch (dir) {
            case NORTH -> 0;
            case SOUTH -> 1;
            case EAST -> 2;
            case WEST -> 3;
            case UP -> 4;
            case DOWN -> 5;
        };
        if(variant == -1) {
            quads.add(core.get(dirIdx * 2));
            quads.add(core.get(dirIdx * 2 + 1));
        } else {
            //TODO
            var shapes = variants.get(variant);
            quads.addAll(shapes[dirIdx]);
        }
    }

    /**
     *
     * @param sprite
     * @param x1 lower
     * @param y1 lower
     * @param z1 lower
     * @param x2 higher
     * @param y2 higher
     * @param z2 higher
     * @param sides
     * @return
     */
    private List<BakedQuad> makeBox(Sprite sprite, int x1, int y1, int z1, int x2, int y2, int z2, byte sides) {
        var result = new ArrayList<BakedQuad>(6);

        //North Z-
        maybeAddQuad(result, ((sides     ) & 1) != 0, sprite, x1, y1, z1, x2, y2, z1, x1, y1, x2, y2, Direction.NORTH);
        maybeAddQuad(result, ((sides     ) & 1) != 0, sprite, x1, y1, z1, x2, y2, z1, x1, y1, x2, y2, Direction.SOUTH);
        //South Z+
        maybeAddQuad(result, ((sides >> 1) & 1) != 0, sprite, x1, y1, z2, x2, y2, z2, x1, y1, x2, y2, Direction.SOUTH);
        maybeAddQuad(result, ((sides >> 1) & 1) != 0, sprite, x1, y1, z2, x2, y2, z2, x1, y1, x2, y2, Direction.NORTH);

        //East X+
        maybeAddQuad(result, ((sides >> 2) & 1) != 0, sprite, x2, y1, z1, x2, y2, z2, z1, y1, z2, y2, Direction.EAST);
        maybeAddQuad(result, ((sides >> 2) & 1) != 0, sprite, x2, y1, z1, x2, y2, z2, z1, y1, z2, y2, Direction.WEST);
        //West X-
        maybeAddQuad(result, ((sides >> 3) & 1) != 0, sprite, x1, y1, z1, x1, y2, z2, z1, y1, z2, y2, Direction.WEST);
        maybeAddQuad(result, ((sides >> 3) & 1) != 0, sprite, x1, y1, z1, x1, y2, z2, z1, y1, z2, y2, Direction.EAST);

        //Up Y+
        maybeAddQuad(result, ((sides >> 4) & 1) != 0, sprite, x1, y2, z1, x2, y2, z2, x1, z1,x2, z2, Direction.UP);
        maybeAddQuad(result, ((sides >> 4) & 1) != 0, sprite, x1, y2, z1, x2, y2, z2, x1, z1,x2, z2, Direction.DOWN);
        //Down Y-
        maybeAddQuad(result, ((sides >> 5) & 1) != 0, sprite, x1, y1, z1, x2, y1, z2, x1, z1, x2, z2, Direction.DOWN);
        maybeAddQuad(result, ((sides >> 5) & 1) != 0, sprite, x1, y1, z1, x2, y1, z2, x1, z1, x2, z2, Direction.UP);
        return result;
    }

    private void maybeAddQuad(List<BakedQuad> quads, boolean condition, Sprite sprite, int x1, int y1, int z1, int x2, int y2, int z2, int u1, int v1, int u2, int v2, Direction dir) {
        if(!condition) {
            return;
        }
        var x1f = x1 / (float) boxSizeResolution;
        var x2f = x2 / (float) boxSizeResolution;
        var y1f = y1 / (float) boxSizeResolution;
        var y2f = y2 / (float) boxSizeResolution;
        var z1f = z1 / (float) boxSizeResolution;
        var z2f = z2 / (float) boxSizeResolution;

        quads.add(QUAD_FACTORY.bake(
                new Vector3f(x1f, y1f, z1f),
                new Vector3f(x2f, y2f, z2f),
                new ModelElementFace(null, -1, null,
                        new ModelElementTexture(new float[] {
                                u1 / (float) boxSizeResolution,
                                v1 / (float) boxSizeResolution,
                                u2 / (float) boxSizeResolution,
                                v2 / (float) boxSizeResolution
                        }, 0)
                ),
                sprite,
                dir,
                SimpleModelBakeSettings.INSTANCE,
                null,
                true,
                null
        ));
    }

    //region Baked Model stuff
    @Override
    public boolean useAmbientOcclusion() {
        return false;
    }

    @Override
    public boolean hasDepth() {
        return false;
    }

    /**
     * Allows control of the lighting when rendering a model in a GUI.
     * <p>
     * True, the model will be lit from the side, like a block.
     * <p>
     * False, the model will be lit from the front, like an item.
     */
    @Override
    public boolean isSideLit() {
        return true;
    }

    @Override
    public boolean isBuiltin() {
        return false;
    }

    /**
     * {@return a texture that represents the model}
     * <p>
     * This is primarily used in particles. For example, block break particles use this sprite.
     */
    @Override
    public Sprite getParticleSprite() {
        return variantsSprites.get(0);
    }

    @Override
    public ModelTransformation getTransformation() {
        return ModelTransformation.NONE;
    }

    @Override
    public ModelOverrideList getOverrides() {
        return ModelOverrideList.EMPTY;
    }
    //endregion

    private static class SimpleModelBakeSettings implements ModelBakeSettings {
        public static final SimpleModelBakeSettings INSTANCE = new SimpleModelBakeSettings();
    }
}
