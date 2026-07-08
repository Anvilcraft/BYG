package potionstudios.byg.fabric.network;

import io.netty.buffer.Unpooled;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import potionstudios.byg.BYG;
import potionstudios.byg.network.packet.BYGS2CPacket;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class FabricNetworkHandler {

    private static final String PACKET_LOCATION = BYG.MOD_ID;

    private static final Map<Class<?>, BiConsumer<?, FriendlyByteBuf>> ENCODERS = new ConcurrentHashMap<>();
    private static final Map<Class<?>, CustomPacketPayload.Type<FabricBufPayload>> PACKET_TYPES = new ConcurrentHashMap<>();

    public static void init() {
        BYGS2CPacket.S2C_PACKETS.forEach(FabricNetworkHandler::register);
    }

    private static <T extends BYGS2CPacket> void register(String path, BYGS2CPacket.Handler<T> handler) {
        registerMessage(path, handler.clazz(), handler.write(), handler.read(), handler.handle());
    }

    private static <T> void registerMessage(String id, Class<T> clazz,
                                            BiConsumer<T, FriendlyByteBuf> encode,
                                            Function<FriendlyByteBuf, T> decode,
                                            BiConsumer<T, Level> handler) {
        CustomPacketPayload.Type<FabricBufPayload> type =
                new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(PACKET_LOCATION, id));
        ENCODERS.put(clazz, encode);
        PACKET_TYPES.put(clazz, type);

        PayloadTypeRegistry.playS2C().register(type, FabricBufPayload.codecFor(type));

        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            ClientProxy.registerClientReceiver(type, decode, handler);
        }
    }

    public static <MSG> void sendToPlayer(ServerPlayer player, MSG packet) {
        CustomPacketPayload.Type<FabricBufPayload> type = PACKET_TYPES.get(packet.getClass());
        @SuppressWarnings("unchecked")
        BiConsumer<MSG, FriendlyByteBuf> encoder = (BiConsumer<MSG, FriendlyByteBuf>) ENCODERS.get(packet.getClass());
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        encoder.accept(packet, buf);
        byte[] bytes = new byte[buf.readableBytes()];
        buf.readBytes(bytes);
        ServerPlayNetworking.send(player, new FabricBufPayload(type, bytes));
    }

    public static <MSG> void sendToAllPlayers(List<ServerPlayer> players, MSG packet) {
        CustomPacketPayload.Type<FabricBufPayload> type = PACKET_TYPES.get(packet.getClass());
        @SuppressWarnings("unchecked")
        BiConsumer<MSG, FriendlyByteBuf> encoder = (BiConsumer<MSG, FriendlyByteBuf>) ENCODERS.get(packet.getClass());
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        encoder.accept(packet, buf);
        byte[] bytes = new byte[buf.readableBytes()];
        buf.readBytes(bytes);
        FabricBufPayload payload = new FabricBufPayload(type, bytes);
        players.forEach(player -> ServerPlayNetworking.send(player, payload));
    }

    public static class ClientProxy {

        public static <T> void registerClientReceiver(CustomPacketPayload.Type<FabricBufPayload> type,
                                                      Function<FriendlyByteBuf, T> decode,
                                                      BiConsumer<T, Level> handler) {
            ClientPlayNetworking.registerGlobalReceiver(type, (payload, context) -> {
                FriendlyByteBuf buf = payload.asBuf();
                context.client().execute(() -> {
                    T packet = decode.apply(buf);
                    ClientLevel level = context.client().level;
                    if (level != null) {
                        try {
                            handler.accept(packet, level);
                        } catch (Throwable throwable) {
                            BYG.logError("Packet failed: " + throwable.getMessage());
                            throw throwable;
                        }
                    }
                });
            });
        }
    }
}
