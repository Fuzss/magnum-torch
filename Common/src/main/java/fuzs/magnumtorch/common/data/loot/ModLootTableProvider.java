package fuzs.magnumtorch.common.data.loot;

import fuzs.magnumtorch.common.init.ModBlocks;
import fuzs.puzzleslib.common.api.data.v3.loot.AbstractBlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;

public class ModLootTableProvider extends AbstractBlockLootSubProvider {

    public ModLootTableProvider(LootTableSubProvider.Context context) {
        super(context);
    }

    @Override
    public void generate() {
        this.dropSelf(ModBlocks.DIAMOND_MAGNUM_TORCH.value());
        this.dropSelf(ModBlocks.EMERALD_MAGNUM_TORCH.value());
        this.dropSelf(ModBlocks.AMETHYST_MAGNUM_TORCH.value());
    }
}
