package fuzs.magnumtorch.common.init;

import fuzs.magnumtorch.common.MagnumTorch;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> MAGNUM_TORCHES_BLOCK_TAG = register("magnum_torches");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, MagnumTorch.id(name));
        }
    }
}
