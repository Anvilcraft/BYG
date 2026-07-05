package potionstudios.byg.mixin.common;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import potionstudios.byg.common.block.BYGBlocks;

@Mixin(WalkNodeEvaluator.class)
public class MixinWalkNodeProcessor {

    @Inject(method = "isBurningBlock", at = @At("HEAD"), cancellable = true)
    private static void byg_isBurningBlock(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.getBlock() == BYGBlocks.FROST_MAGMA.get()) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getPathTypeFromState", at = @At("RETURN"), cancellable = true)
    private static void byg_avoidQuartzCrystals(BlockGetter blockGetter, BlockPos blockPos, CallbackInfoReturnable<PathType> cir) {
        BlockState blockState = blockGetter.getBlockState(blockPos);
        if (blockState.is(BYGBlocks.QUARTZ_CRYSTAL.get())) {
            cir.setReturnValue(PathType.DAMAGE_OTHER);
        }
    }

}
