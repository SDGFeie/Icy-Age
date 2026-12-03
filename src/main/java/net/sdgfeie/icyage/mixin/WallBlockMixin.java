package net.sdgfeie.icyage.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.WallBlock;
import net.minecraft.util.shape.VoxelShape;
import net.sdgfeie.icyage.IcyAgeConfig;
import net.sdgfeie.icyage.overlay.OverlayManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(WallBlock.class)
public class WallBlockMixin {
    @Inject(method = "getShapeMap", at = @At("RETURN"), cancellable = true)
    private void addOverlayStates(float f, float g, float h, float i, float j, float k, CallbackInfoReturnable<Map<BlockState, VoxelShape>> cir) {
        Map<BlockState, VoxelShape> original = cir.getReturnValue();
        Map<BlockState, VoxelShape> updated = new HashMap<>(original);

        for (Map.Entry<BlockState, VoxelShape> entry : original.entrySet()) {
            BlockState state = entry.getKey();
            if (OverlayManager.canHaveOverlay(state.getBlock())) updated.put(state.with(OverlayManager.SHOW_OVERLAY, false), entry.getValue());
        }
        cir.setReturnValue(Map.copyOf(updated));
    }
}
