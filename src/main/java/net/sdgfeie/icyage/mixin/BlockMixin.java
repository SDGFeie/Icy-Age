package net.sdgfeie.icyage.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.sdgfeie.icyage.overlay.OverlayManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public abstract class BlockMixin {
    @Shadow protected abstract Block asBlock();

    @Inject(method = "getDefaultState", at = @At("RETURN"), cancellable = true)
    private void addOverlayDefaultState(CallbackInfoReturnable<BlockState> cir) {
        BlockState state = cir.getReturnValue();
        if (OverlayManager.canHaveOverlay(state.getBlock())) cir.setReturnValue(state.with(OverlayManager.SHOW_OVERLAY, true));
    }

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;appendProperties(Lnet/minecraft/state/StateManager$Builder;)V"))
    private void addOverlayProperty(AbstractBlock.Settings settings, CallbackInfo ci, @Local(ordinal = 0) StateManager.Builder<Block, BlockState> builder) {
        if (OverlayManager.canHaveOverlay(asBlock())) builder.add(OverlayManager.SHOW_OVERLAY);
    }
}
