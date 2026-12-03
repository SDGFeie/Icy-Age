package net.sdgfeie.icyage.overlay.client;

import net.fabricmc.fabric.api.renderer.v1.RendererAccess;
import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.fabricmc.fabric.api.renderer.v1.material.RenderMaterial;
import net.fabricmc.fabric.api.renderer.v1.mesh.MutableQuadView;
import net.fabricmc.fabric.api.renderer.v1.model.ForwardingBakedModel;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import net.sdgfeie.icyage.IcyAgeClient;
import net.sdgfeie.icyage.overlay.OverlayManager;
import java.util.Objects;
import java.util.function.Supplier;

public class OverlayBakedModel extends ForwardingBakedModel {

    public OverlayBakedModel(BakedModel model) {
        this.wrapped = model;
    }

    @Override
    public void emitBlockQuads(BlockRenderView blockView, BlockState state, BlockPos pos, Supplier<Random> randomSupplier, RenderContext context) {
        wrapped.emitBlockQuads(blockView, state, pos, randomSupplier, context);

        Sprite sprite = IcyAgeClient.getOverlaySprite();
        if (sprite != null && OverlayManager.canHaveOverlay(state.getBlock())) {
            RenderMaterial material = Objects.requireNonNull(RendererAccess.INSTANCE.getRenderer())
                    .materialFinder()
                    .blendMode(BlendMode.TRANSLUCENT)
                    .emissive(true)
                    .disableDiffuse(true)
                    .find();


            context.pushTransform(quad -> {
                quad.material(material);
                quad.spriteBake(sprite, MutableQuadView.BAKE_LOCK_UV);
                quad.colorIndex(-1);

                for (int i = 0; i < 4; i++) quad.color(i, 0x80FFFFFF);

                return state.get(OverlayManager.SHOW_OVERLAY);
            });

            wrapped.emitBlockQuads(blockView, state, pos, randomSupplier, context);

            context.popTransform();
        }
    }
}
