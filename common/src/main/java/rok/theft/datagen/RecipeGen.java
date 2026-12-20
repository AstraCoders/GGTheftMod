package rok.theft.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import rok.theft.init.Registry;

import java.util.concurrent.CompletableFuture;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/04/2024
 */
public class RecipeGen extends RecipeProvider {
	private static final TagKey<Item> LEATHER = TagKey.create(
			Registries.ITEM, Identifier.fromNamespaceAndPath("c", "leathers"));

	protected RecipeGen(HolderLookup.Provider registries, RecipeOutput output) {
		super(registries, output);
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

	public static final class Runner extends RecipeProvider.Runner {
		public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
			return new RecipeGen(provider, output);
		}

		@Override
		public String getName() {
			return "Theft Recipes";
		}
	}
}
