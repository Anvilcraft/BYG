package potionstudios.byg.fabric.network;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record FabricBufPayload(CustomPacketPayload.Type<FabricBufPayload> payloadType, byte[] data)
        implements CustomPacketPayload {

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return payloadType;
    }

    public FriendlyByteBuf asBuf() {
        return new FriendlyByteBuf(Unpooled.wrappedBuffer(data));
    }

    public static StreamCodec<FriendlyByteBuf, FabricBufPayload> codecFor(CustomPacketPayload.Type<FabricBufPayload> type) {
        return StreamCodec.of(
            (buf, payload) -> buf.writeBytes(payload.data()),
            buf -> {
                byte[] bytes = new byte[buf.readableBytes()];
                buf.readBytes(bytes);
                return new FabricBufPayload(type, bytes);
            }
        );
    }
}
