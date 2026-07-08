package potionstudios.byg.mixin.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import potionstudios.byg.common.block.BYGBlocks;

@Mixin(NodeEvaluator.class)
public class MixinNodeEvaluator {

    @Inject(method = "isBurningBlock", at = @At("HEAD"), cancellable = true)
    private static void byg_isBurningBlock(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.getBlock() == BYGBlocks.FROST_MAGMA.get()) {
            cir.setReturnValue(true);
        }
    }
    
}
