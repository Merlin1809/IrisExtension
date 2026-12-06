package merlin1809.irisextension.networking;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record FishingUniformsPayload(float x, float y, float z) implements CustomPacketPayload {
   public static final Identifier FISH_PAYLOAD_ID = Identifier.fromNamespaceAndPath("iris-extension", "fish_position");
   public static final CustomPacketPayload.Type<FishingUniformsPayload> ID = new CustomPacketPayload.Type<>(FISH_PAYLOAD_ID);
   public static final StreamCodec<RegistryFriendlyByteBuf, FishingUniformsPayload> CODEC = StreamCodec.composite(
       ByteBufCodecs.FLOAT, FishingUniformsPayload::x,
       ByteBufCodecs.FLOAT, FishingUniformsPayload::y,
       ByteBufCodecs.FLOAT, FishingUniformsPayload::z,
       FishingUniformsPayload::new
    );

   @Override
   public Type<? extends CustomPacketPayload> type() {
       return ID;
   }
}
