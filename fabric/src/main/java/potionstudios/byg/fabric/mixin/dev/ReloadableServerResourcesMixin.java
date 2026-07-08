package potionstudios.byg.fabric.mixin.dev;

import net.minecraft.server.ReloadableServerResources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import potionstudios.byg.fabric.FabricModPlatform;

@Mixin(ReloadableServerResources.class)
public class ReloadableServerResourcesMixin {

    @Inject(at = @At("TAIL"), method = "updateRegistryTags()V")
    private void byg$updateRegistryTags(CallbackInfo ci) {
        FabricModPlatform.TAGS_UPDATED_EVENT.invoker();
    }

}
