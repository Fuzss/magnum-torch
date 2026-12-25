package fuzs.magnumtorch.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final Holder.Reference<Item> DIAMOND_MAGNUM_TORCH = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.DIAMOND_MAGNUM_TORCH);
    public static final Holder.Reference<Item> EMERALD_MAGNUM_TORCH = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.EMERALD_MAGNUM_TORCH);
    public static final Holder.Reference<Item> AMETHYST_MAGNUM_TORCH = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.AMETHYST_MAGNUM_TORCH);

    public static void bootstrap() {
        // NO-OP
    }
}
