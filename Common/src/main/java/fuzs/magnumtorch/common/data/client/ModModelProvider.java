package fuzs.magnumtorch.common.data.client;

import fuzs.magnumtorch.common.MagnumTorch;
import fuzs.magnumtorch.common.init.ModRegistry;
import fuzs.puzzleslib.common.api.client.data.v3.models.AbstractModelProvider;
import fuzs.puzzleslib.common.api.client.data.v3.models.ModelTemplateHelper;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class ModModelProvider extends AbstractModelProvider {
    public static final ModelTemplate MAGNUM_TORCH_TEMPLATE = ModelTemplateHelper.createBlockModelTemplate(MagnumTorch.id(
            "template_magnum_torch"), TextureSlot.TEXTURE);
    public static final TexturedModel.Provider MAGNUM_TORCH_PROVIDER = TexturedModel.createDefault(TextureMapping::defaultTexture,
            MAGNUM_TORCH_TEMPLATE);

    public ModModelProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addBlockModels(BlockModelGenerators builder) {
        this.createMagnumTorch(ModRegistry.DIAMOND_MAGNUM_TORCH_BLOCK.value(), builder);
        this.createMagnumTorch(ModRegistry.EMERALD_MAGNUM_TORCH_BLOCK.value(), builder);
        this.createMagnumTorch(ModRegistry.AMETHYST_MAGNUM_TORCH_BLOCK.value(), builder);
    }

    public final void createMagnumTorch(Block block, BlockModelGenerators builder) {
        Identifier modelId = MAGNUM_TORCH_PROVIDER.create(block, builder.modelOutput);
        builder.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block,
                BlockModelGenerators.plainVariant(modelId)));
        builder.registerSimpleFlatItemModel(block.asItem());
    }
}
