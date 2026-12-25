package fuzs.magnumtorch.common.world.level.block;

import fuzs.magnumtorch.common.MagnumTorch;
import fuzs.magnumtorch.common.config.ServerConfig;
import fuzs.puzzleslib.common.api.network.v4.codec.ExtraStreamCodecs;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

import java.util.Locale;

public enum MagnumTorchType implements StringRepresentable {
    DIAMOND {
        @Override
        public ServerConfig.MagnumTorchConfig getConfig() {
            return MagnumTorch.CONFIG.get(ServerConfig.class).diamond;
        }
    },
    EMERALD {
        @Override
        public ServerConfig.MagnumTorchConfig getConfig() {
            return MagnumTorch.CONFIG.get(ServerConfig.class).emerald;
        }
    },
    AMETHYST {
        @Override
        public ServerConfig.MagnumTorchConfig getConfig() {
            return MagnumTorch.CONFIG.get(ServerConfig.class).amethyst;
        }
    };

    public static final StringRepresentable.EnumCodec<MagnumTorchType> CODEC = StringRepresentable.fromEnum(
            MagnumTorchType::values);
    public static final StreamCodec<ByteBuf, MagnumTorchType> STREAM_CODEC = ExtraStreamCodecs.fromEnum(MagnumTorchType::values);

    public abstract ServerConfig.MagnumTorchConfig getConfig();

    @Override
    public String getSerializedName() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
