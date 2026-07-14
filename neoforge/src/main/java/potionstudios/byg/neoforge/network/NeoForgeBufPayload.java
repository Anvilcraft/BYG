package potionstudios.byg.neoforge.network;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record NeoForgeBufPayload(CustomPacketPayload.Type<NeoForgeBufPayload> payloadType, byte[] data)
        implements CustomPacketPayload {

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return payloadType;
    }

    public FriendlyByteBuf asBuf() {
        return new FriendlyByteBuf(Unpooled.wrappedBuffer(data));
    }

    public static StreamCodec<FriendlyByteBuf, NeoForgeBufPayload> codecFor(CustomPacketPayload.Type<NeoForgeBufPayload> type) {
        return StreamCodec.of(
            (buf, payload) -> buf.writeBytes(payload.data()),
            buf -> {
                byte[] bytes = new byte[buf.readableBytes()];
                buf.readBytes(bytes);
                return new NeoForgeBufPayload(type, bytes);
            }
        );
    }
}
