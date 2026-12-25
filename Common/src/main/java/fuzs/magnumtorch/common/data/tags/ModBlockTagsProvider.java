package fuzs.magnumtorch.common.data.tags;

import fuzs.magnumtorch.common.init.ModRegistry;
import fuzs.magnumtorch.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class ModBlockTagsProvider extends AbstractTagsProvider<Block> {

    public ModBlockTagsProvider(DataProviderContext context) {
        super(Registries.BLOCK, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.Blocks.MAGNUM_TORCHES)
                .add(ModRegistry.DIAMOND_MAGNUM_TORCH_BLOCK,
                        ModRegistry.EMERALD_MAGNUM_TORCH_BLOCK,
                        ModRegistry.AMETHYST_MAGNUM_TORCH_BLOCK);
        this.tag(BlockTags.MINEABLE_WITH_AXE).addTag(ModTags.Blocks.MAGNUM_TORCHES);
        this.tag(BlockTags.WALL_POST_OVERRIDE).addTag(ModTags.Blocks.MAGNUM_TORCHES);
    }
}
