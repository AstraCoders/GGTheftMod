package rok.theft.datagen;

import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/04/2026
 */
public final class DataGenerator {
    private DataGenerator() {}

    public static void onGatherData(GatherDataRegistryEntriesEvent event) {
        event.recipe(RecipeGen::new);
    }
}
