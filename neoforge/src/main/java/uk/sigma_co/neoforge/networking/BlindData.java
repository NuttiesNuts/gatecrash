package uk.sigma_co.neoforge.networking;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import uk.sigma_co.Gatecrash;

public record BlindData(float time) implements CustomPacketPayload {

        public static final CustomPacketPayload.Type<BlindData> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Gatecrash.MOD_ID, "blind_data"));

        public static final StreamCodec<ByteBuf, BlindData> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.FLOAT,
                BlindData::time,
                BlindData::new
        );

        @Override
        public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }

}
