package potionstudios.byg.neoforge.mixin.dev;

import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ModelProvider.class)
public interface ModelProviderAccess {
    @Accessor(value = "TEXTURE", remap = false)
    static ExistingFileHelper.ResourceType getTexture() {
        throw new Error("Mixin failed!");
    }
}
