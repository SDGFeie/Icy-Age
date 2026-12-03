package net.sdgfeie.icyage.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.block.BlockModels;
import net.minecraft.client.render.model.BakedModel;
import net.sdgfeie.icyage.overlay.OverlayManager;
import net.sdgfeie.icyage.overlay.client.OverlayBakedModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockModels.class)
public class BlockModelsMixin {
    @Inject(method = "getModel", at = @At("RETURN"), cancellable = true)
    private void replaceModel(BlockState state, CallbackInfoReturnable<BakedModel> cir) {
        if (OverlayManager.canHaveOverlay(state.getBlock())) {
            BakedModel original = cir.getReturnValue();
            cir.setReturnValue(new OverlayBakedModel(original));
        }
    }
}
