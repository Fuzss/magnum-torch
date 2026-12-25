package fuzs.magnumtorch.common.data.recipes;

import fuzs.magnumtorch.common.init.ModBlocks;
import fuzs.puzzleslib.common.api.data.v3.recipes.AbstractRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

public class ModRecipeProvider extends AbstractRecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    public void buildRecipes() {
        this.magnumTorch(ModBlocks.DIAMOND_MAGNUM_TORCH.value(), Items.DIAMOND);
        this.magnumTorch(ModBlocks.EMERALD_MAGNUM_TORCH.value(), Items.EMERALD);
        this.magnumTorch(ModBlocks.AMETHYST_MAGNUM_TORCH.value(), Items.AMETHYST_SHARD);
    }

    public final void magnumTorch(ItemLike resultItem, ItemLike ingredientItem) {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.DECORATIONS, resultItem)
                .define('L', ItemTags.LOGS)
                .define('T', Items.FIRE_CHARGE)
                .define('G', Items.GOLD_INGOT)
                .define('#', ingredientItem)
                .pattern("GTG")
                .pattern("#L#")
                .pattern("#L#")
                .unlockedBy(getHasName(ingredientItem), this.has(ingredientItem))
                .save(this.output);
    }
}
