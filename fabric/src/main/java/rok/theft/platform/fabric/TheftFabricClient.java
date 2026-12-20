package rok.theft.platform.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.registries.BuiltInRegistries;
import rok.theft.Events;
import rok.theft.client.TheftChestScreen;
import rok.theft.container.CustomChestContainer;
import rok.theft.init.Registry;

public final class TheftFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        net.minecraft.core.Registry.register(
                BuiltInClientRegistries.MENU_SCREEN,
                BuiltInRegistries.MENU.getKey(Registry.CUSTOM_CHEST.get()),
                (MenuScreens.ScreenConstructor<CustomChestContainer, TheftChestScreen>) TheftChestScreen::new
        );
        FabricNetwork.registerClient();
        ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> {
            if (Events.cancelTooltip(stack)) lines.clear();
        });
    }
}
