package fuzs.magnumtorch.common.init;

import fuzs.magnumtorch.common.MagnumTorch;
import fuzs.magnumtorch.common.attachment.TorchPositions;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.Level;

public class ModRegistry {
    public static final RegistryManager REGISTRIES = RegistryManager.from(MagnumTorch.MOD_ID);
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            ModItems.DIAMOND_MAGNUM_TORCH);

    public static final DataAttachmentType<Level, TorchPositions> TORCH_POSITIONS_ATTACHMENT_TYPE = DataAttachmentRegistry.<TorchPositions>levelBuilder()
            .persistent(TorchPositions.CODEC)
            .build(MagnumTorch.id("torch_positions"));

    public static void bootstrap() {
        ModBlocks.bootstrap();
        ModItems.bootstrap();
    }
}
