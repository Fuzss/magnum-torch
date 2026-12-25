package fuzs.magnumtorch.common.init;

import fuzs.magnumtorch.common.MagnumTorch;
import fuzs.magnumtorch.common.attachment.TorchPositions;
import fuzs.magnumtorch.common.world.level.block.MagnumTorchBlock;
import fuzs.magnumtorch.common.world.level.block.MagnumTorchType;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class ModRegistry {
    public static final RegistryManager REGISTRIES = RegistryManager.from(MagnumTorch.MOD_ID);
    public static final Holder.Reference<Block> DIAMOND_MAGNUM_TORCH_BLOCK = REGISTRIES.registerBlock(
            "diamond_magnum_torch",
            (BlockBehaviour.Properties properties) -> new MagnumTorchBlock(MagnumTorchType.DIAMOND, properties),
            ModRegistry::magnumTorchProperties);
    public static final Holder.Reference<Block> EMERALD_MAGNUM_TORCH_BLOCK = REGISTRIES.registerBlock(
            "emerald_magnum_torch",
            (BlockBehaviour.Properties properties) -> new MagnumTorchBlock(MagnumTorchType.EMERALD, properties),
            ModRegistry::magnumTorchProperties);
    public static final Holder.Reference<Block> AMETHYST_MAGNUM_TORCH_BLOCK = REGISTRIES.registerBlock(
            "amethyst_magnum_torch",
            (BlockBehaviour.Properties properties) -> new MagnumTorchBlock(MagnumTorchType.AMETHYST, properties),
            ModRegistry::magnumTorchProperties);
    public static final Holder.Reference<Item> DIAMOND_MAGNUM_TORCH_ITEM = REGISTRIES.registerBlockItem(
            DIAMOND_MAGNUM_TORCH_BLOCK);
    public static final Holder.Reference<Item> EMERALD_MAGNUM_TORCH_ITEM = REGISTRIES.registerBlockItem(
            EMERALD_MAGNUM_TORCH_BLOCK);
    public static final Holder.Reference<Item> AMETHYST_MAGNUM_TORCH_ITEM = REGISTRIES.registerBlockItem(
            AMETHYST_MAGNUM_TORCH_BLOCK);
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            DIAMOND_MAGNUM_TORCH_ITEM);

    public static final DataAttachmentType<Level, TorchPositions> TORCH_POSITIONS_ATTACHMENT_TYPE = DataAttachmentRegistry.<TorchPositions>levelBuilder()
            .persistent(TorchPositions.CODEC)
            .build(MagnumTorch.id("torch_positions"));

    public static void bootstrap() {
        // NO-OP
    }

    private static BlockBehaviour.Properties magnumTorchProperties() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).lightLevel((BlockState state) -> {
            return 10;
        });
    }
}
