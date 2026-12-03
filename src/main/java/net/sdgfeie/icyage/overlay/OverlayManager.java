package net.sdgfeie.icyage.overlay;

import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sdgfeie.icyage.IcyAge;
import net.sdgfeie.icyage.IcyAgeConfig;

public class OverlayManager {
    public static final BooleanProperty SHOW_OVERLAY = BooleanProperty.of("show_overlay");
    public static final TagKey<Block> NO_OVERLAY = TagKey.of(RegistryKeys.BLOCK, IcyAge.id("no_overlay"));


    public static boolean canHaveOverlay(Block block) {
        boolean isAir = block instanceof AirBlock;
        boolean inTag = block.getRegistryEntry().isIn(NO_OVERLAY);
        return !isAir && !inTag;
    }

    public static float getSlipperiness(Block block, World world, BlockPos pos) {
        if (OverlayManager.canHaveOverlay(block)) {
            BlockState state = world.getBlockState(pos);
            if (state.get(OverlayManager.SHOW_OVERLAY)) return IcyAgeConfig.slipperiness;
        }
        return block.getSlipperiness();
    }

    public static void register() {
    }
}
