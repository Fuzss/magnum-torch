package fuzs.magnumtorch.common.init;

import fuzs.magnumtorch.common.world.level.block.MagnumTorchBlock;
import fuzs.magnumtorch.common.world.level.block.MagnumTorchType;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class ModBlocks {
    public static final Holder.Reference<Block> DIAMOND_MAGNUM_TORCH = ModRegistry.REGISTRIES.registerBlock(
            "diamond_magnum_torch",
            (BlockBehaviour.Properties properties) -> new MagnumTorchBlock(MagnumTorchType.DIAMOND, properties),
            ModBlocks::magnumTorchProperties);
    public static final Holder.Reference<Block> EMERALD_MAGNUM_TORCH = ModRegistry.REGISTRIES.registerBlock(
            "emerald_magnum_torch",
            (BlockBehaviour.Properties properties) -> new MagnumTorchBlock(MagnumTorchType.EMERALD, properties),
            ModBlocks::magnumTorchProperties);
    public static final Holder.Reference<Block> AMETHYST_MAGNUM_TORCH = ModRegistry.REGISTRIES.registerBlock(
            "amethyst_magnum_torch",
            (BlockBehaviour.Properties properties) -> new MagnumTorchBlock(MagnumTorchType.AMETHYST, properties),
            ModBlocks::magnumTorchProperties);

    public static void bootstrap() {
        // NO-OP
    }

    private static BlockBehaviour.Properties magnumTorchProperties() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).lightLevel((BlockState state) -> {
            return 10;
        });
    }
}
