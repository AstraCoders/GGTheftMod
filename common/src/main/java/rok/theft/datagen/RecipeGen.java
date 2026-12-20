package rok.theft.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import rok.theft.init.Registry;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/04/2024
 */
public class RecipeGen extends RecipeProvider {
	private static final TagKey<Item> LEATHER = TagKey.create(
			Registries.ITEM, Identifier.fromNamespaceAndPath("c", "leathers"));

	public RecipeGen(BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
		super(recipeContext, advancementContext);
	}

	@Override
	public void buildRecipes() {
		this.shaped(RecipeCategory.MISC, Registry.THIEF_GLOVE.get())
				.define('L', LEATHER)
				.pattern("LLL")
				.pattern(" LL")
				.pattern("LLL")
				.unlockedBy("has_item", this.has(LEATHER))
				.save(this.output);
	}
}
