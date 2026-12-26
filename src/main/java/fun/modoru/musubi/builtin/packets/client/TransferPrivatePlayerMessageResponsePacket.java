package fun.modoru.musubi.builtin.packets.client;

import fun.modoru.musubi.builtin.data.user.Identifier;
import fun.modoru.musubi.data.Codec;
import fun.modoru.musubi.data.Codecs;
import fun.modoru.musubi.packet.Direction;
import fun.modoru.musubi.packet.PacketDefinition;
import fun.modoru.musubi.util.DataUtil;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

public record TransferPrivatePlayerMessageResponsePacket(UUID requestUuid, Result result, @Nullable Identifier receiverIdentifier, Object @Nullable [] receiverPropertiesValues) {

    public enum Result {
        SUCCESS,
        BLOCKED,
        OFFLINE,
        NO_PLAYER;

        public static final Codec<Result> CODEC = Codecs.enumCodec(Result.class);

    }

    public static final PacketDefinition<TransferPrivatePlayerMessageResponsePacket> DEFINITION = new PacketDefinition<>(
            Direction.CLIENT,
            Integer.MIN_VALUE,
            input -> new TransferPrivatePlayerMessageResponsePacket(
                    DataUtil.readUuid(input),
                    Result.CODEC.read(input),
                    DataUtil.readNullable(input, Identifier.CODEC),
                    DataUtil.readNullable(input, UserDataPacket.USER_PROPERTIES_VALUES_CODEC)
            ),
            (output, element) -> DataUtil.writeSequentially(
                    output,
                    Codecs.UUID, Result.CODEC,
                    DataUtil.nullableWriter(Identifier.CODEC), DataUtil.nullableWriter(UserDataPacket.USER_PROPERTIES_VALUES_CODEC),
                    element.requestUuid, element.result,
                    element.receiverIdentifier, element.receiverPropertiesValues
            )
    );

}
