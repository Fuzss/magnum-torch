package fuzs.magnumtorch.common.attachment;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fuzs.magnumtorch.common.config.ShapeType;
import fuzs.magnumtorch.common.world.level.block.MagnumTorchType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;

import java.util.function.LongConsumer;

public record BlockArea(BlockPos position, int horizontalRange, int verticalRange, ShapeType shape) {
    public static final MapCodec<BlockArea> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(BlockPos.CODEC.fieldOf(
                    "position").forGetter(BlockArea::position),
            ExtraCodecs.POSITIVE_INT.fieldOf("horizontal_range").forGetter(BlockArea::horizontalRange),
            ExtraCodecs.POSITIVE_INT.fieldOf("vertical_range").forGetter(BlockArea::verticalRange),
            ShapeType.CODEC.fieldOf("shape").forGetter(BlockArea::shape)).apply(instance, BlockArea::new));

    BlockArea(MagnumTorchType type, BlockPos position) {
        this(position,
                type.getConfig().horizontalRange(),
                type.getConfig().verticalRange(),
                type.getConfig().shapeType);
    }

    public boolean isPositionInside(BlockPos blockPos) {
        return this.shape().isPositionInside(this.position(), blockPos, this.horizontalRange(), this.verticalRange());
    }

    public void getAllChunkColumns(LongConsumer columnConsumer) {
        getAllChunkColumns(this.position(), this.horizontalRange(), this.verticalRange(), this.shape(), columnConsumer);
    }

    public static void getAllChunkColumns(BlockPos blockPos, int horizontalRange, int verticalRange, ShapeType shapeType, LongConsumer columnConsumer) {
        int minColumnX = SectionPos.blockToSectionCoord(blockPos.getX() - horizontalRange);
        int maxColumnX = SectionPos.blockToSectionCoord(blockPos.getX() + horizontalRange);
        int minColumnZ = SectionPos.blockToSectionCoord(blockPos.getZ() - horizontalRange);
        int maxColumnZ = SectionPos.blockToSectionCoord(blockPos.getZ() + horizontalRange);
        for (int columnX = minColumnX; columnX <= maxColumnX; columnX++) {
            int posX = getClosestCoordinate(blockPos.getX(), columnX);
            for (int columnZ = minColumnZ; columnZ <= maxColumnZ; columnZ++) {
                int posZ = getClosestCoordinate(blockPos.getZ(), columnZ);
                if (shapeType.isPositionInside(blockPos.getX(),
                        blockPos.getY(),
                        blockPos.getZ(),
                        posX,
                        blockPos.getY(),
                        posZ,
                        horizontalRange,
                        verticalRange)) {
                    columnConsumer.accept(ChunkPos.pack(columnX, columnZ));
                }
            }
        }
    }

    private static int getClosestCoordinate(int blockCoordinate, int columnCoordinate) {
        int min = SectionPos.sectionToBlockCoord(columnCoordinate);
        if (blockCoordinate < min) {
            return min;
        }

        int max = SectionPos.sectionToBlockCoord(columnCoordinate, 15);
        if (blockCoordinate > max) {
            return max;
        }

        return blockCoordinate;
    }
}
