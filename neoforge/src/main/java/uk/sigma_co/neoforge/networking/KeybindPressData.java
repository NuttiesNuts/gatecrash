package uk.sigma_co.neoforge.networking;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import uk.sigma_co.Gatecrash;

public record KeybindPressData(String ability) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<KeybindPressData> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Gatecrash.MOD_ID, "keybind_data"));

    public static final StreamCodec<ByteBuf, KeybindPressData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            KeybindPressData::ability,
            KeybindPressData::new
    );
    
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
