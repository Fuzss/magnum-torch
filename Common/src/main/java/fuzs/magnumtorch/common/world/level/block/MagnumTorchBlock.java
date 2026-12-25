package fuzs.magnumtorch.common.world.level.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MagnumTorchBlock extends BaseTorchBlock {
    private static final VoxelShape SHAPE = Block.column(4.0, 0.0, 16.0);

    private final MagnumTorchType type;

    public MagnumTorchBlock(MagnumTorchType type, Properties properties) {
        super(properties);
        this.type = type;
    }

    public MagnumTorchType getType() {
        return this.type;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    /**
     * @see net.minecraft.world.level.block.TorchBlock
     */
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        double x = (double) pos.getX() + 0.5;
        double y = (double) pos.getY() + 1.125;
        double z = (double) pos.getZ() + 0.5;
        level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0, 0.0, 0.0);
        level.addParticle(ParticleTypes.FLAME, x, y, z, 0.0, 0.0, 0.0);
    }
}
