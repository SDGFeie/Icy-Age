package net.sdgfeie.icyage.mixin;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LightType;
import net.sdgfeie.icyage.overlay.OverlayManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractBlock.class)
public abstract class AbstractBlockMixin {

    @Inject(method = "randomTick", at = @At("HEAD"))
    private void spreadState(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {
        if (OverlayManager.canHaveOverlay(state.getBlock()) && state.get(OverlayManager.SHOW_OVERLAY)) {
            if (world.getLightLevel(LightType.BLOCK, pos) > 11 - state.getOpacity(world, pos)) {
                BlockState meltedState = state.with(OverlayManager.SHOW_OVERLAY, false);
                world.setBlockState(pos, meltedState);
                world.updateNeighbor(pos, meltedState.getBlock(), pos);
            }
        }
    }
}
