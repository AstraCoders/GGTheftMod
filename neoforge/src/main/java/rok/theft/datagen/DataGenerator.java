package rok.theft.datagen;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/04/2026
 */
public final class DataGenerator {
    private DataGenerator() {}

    public static void onGatherData(GatherDataEvent.Server event) {
        event.getDefaultPackGenerator().createReloadableRegistryObjects(
                new RegistrySetBuilder().add(RecipeProvider.asBootstrap(RecipeGen::new))
        );
    }
}
