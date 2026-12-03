package net.sdgfeie.icyage.mixin;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.sdgfeie.icyage.IcyAgeConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public class BiomeMixin {
    @Inject(method = "doesNotSnow", at = @At("HEAD"), cancellable = true)
    private void onlySnow(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (IcyAgeConfig.onlySnow) cir.setReturnValue(false);
    }
}
