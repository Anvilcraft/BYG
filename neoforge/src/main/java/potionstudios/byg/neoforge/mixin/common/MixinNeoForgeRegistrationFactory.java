package potionstudios.byg.neoforge.mixin.common;

import java.lang.reflect.Field;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import potionstudios.byg.reg.specialised.BlockRegistrationProvider;

@Mixin(targets = {"potionstudios.byg.reg.neoforge.NeoForgeRegistrationFactory"})
public class MixinNeoForgeRegistrationFactory {

    @Shadow
    static IEventBus getBus(String modId) {
        throw new Error("Mixin did not apply");
    }

    @Inject(method = "block", at = @At("RETURN"))
    protected void onBlockCreate(String modId, CallbackInfoReturnable<BlockRegistrationProvider> cir) {
        IEventBus bus = getBus(modId);
        BlockRegistrationProvider provider = cir.getReturnValue();
        registerBlockProviderToEventBus(provider, bus);
    }

    private static void registerBlockProviderToEventBus(Object provider, IEventBus bus) {
        Class<?> clazz = provider.getClass();
        while (clazz != null && clazz != Object.class) {
            try {
                Field f = clazz.getDeclaredField("registry");
                f.setAccessible(true);
                ((DeferredRegister<?>) f.get(provider)).register(bus);
                return;
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("No field 'registry' field in " + provider.getClass());
    }
    
}
