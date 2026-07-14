package potionstudios.byg.neoforge.network;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import potionstudios.byg.BYG;
import potionstudios.byg.network.packet.BYGS2CPacket;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class NeoForgeNetworkHandler {
    private static final Map<Class<?>, BiConsumer<?, FriendlyByteBuf>> ENCODERS = new ConcurrentHashMap<>();
    private static final Map<Class<?>, CustomPacketPayload.Type<NeoForgeBufPayload>> PACKET_TYPES = new ConcurrentHashMap<>();

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(BYG.MOD_ID);
        BYGS2CPacket.S2C_PACKETS.forEach((path, handler) -> register(registrar, path, handler));
    }

    private static <T extends BYGS2CPacket> void register(PayloadRegistrar registrar, String path, BYGS2CPacket.Handler<T> handler) {
        CustomPacketPayload.Type<NeoForgeBufPayload> type =
                new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(BYG.MOD_ID, path));
        ENCODERS.put(handler.clazz(), handler.write());
        PACKET_TYPES.put(handler.clazz(), type);

        registrar.playToClient(type, NeoForgeBufPayload.codecFor(type),
                (payload, context) -> handleClient(payload, context, handler.read(), handler.handle()));
    }

    private static <T extends BYGS2CPacket> void handleClient(NeoForgeBufPayload payload, IPayloadContext context,
                                                               Function<FriendlyByteBuf, T> decode,
                                                               BiConsumer<T, Level> handle) {
        T packet = decode.apply(payload.asBuf());
        context.enqueueWork(() -> handle.accept(packet, context.player().level()));
    }

    @SuppressWarnings("unchecked")
    public static void sendToPlayer(ServerPlayer player, Object packet) {
        CustomPacketPayload.Type<NeoForgeBufPayload> type = PACKET_TYPES.get(packet.getClass());
        BiConsumer<Object, FriendlyByteBuf> encoder = (BiConsumer<Object, FriendlyByteBuf>) ENCODERS.get(packet.getClass());
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        encoder.accept(packet, buf);
        byte[] bytes = new byte[buf.readableBytes()];
        buf.readBytes(bytes);
        PacketDistributor.sendToPlayer(player, new NeoForgeBufPayload(type, bytes));
    }

}
