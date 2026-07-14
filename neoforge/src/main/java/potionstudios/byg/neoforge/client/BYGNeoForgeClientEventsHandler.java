package potionstudios.byg.neoforge.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import potionstudios.byg.client.BYGClient;
import potionstudios.byg.client.BYGEntityRenderers;
import potionstudios.byg.client.textures.renders.BYGRenderTypes;
import potionstudios.byg.client.textures.ColorManager;

@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class BYGNeoForgeClientEventsHandler {

    @SubscribeEvent
    public static void clientLoad(FMLClientSetupEvent event) {
        BYGClient.load();
        BYGRenderTypes.renderTypes(blockRenderTypeMap -> blockRenderTypeMap.forEach(ItemBlockRenderTypes::setRenderLayer));
        BYGNeoForgeClient.client();
        event.enqueueWork(BYGClient::threadSafeLoad);
    }

    @SubscribeEvent
    public static void byg_onColorHandlerEvent$Block(RegisterColorHandlersEvent.Block event) {
        ColorManager.onBlockColorsInit(event.getBlockColors());
    }

    @SubscribeEvent
    public static void byg_onColorHandlerEvent$Item(RegisterColorHandlersEvent.Item event) {
        ColorManager.onItemColorsInit(event.getBlockColors(), event.getItemColors());
    }

    @SubscribeEvent
    public static void byg_onEntityRenderersEvent$RegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BYGEntityRenderers.register(event::registerEntityRenderer);
    }

    @SubscribeEvent
    public static void byg_registerParticleFactories(RegisterParticleProvidersEvent event) {
        BYGClient.registerParticles(Minecraft.getInstance().particleEngine::register);
    }
}
