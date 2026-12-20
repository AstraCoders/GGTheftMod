package rok.theft.platform.neoforge;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import rok.theft.Theft;
import rok.theft.client.TheftChestScreen;
import rok.theft.container.CustomChestContainer;
import rok.theft.init.Registry;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/10/2026
 */
@EventBusSubscriber(modid = Theft.MOD_ID, value = Dist.CLIENT)
final class NeoForgeClientEvents {
    @SubscribeEvent
    public static void registerScreens(RegisterEvent event) {
        event.register(ClientRegistries.MENU_SCREEN, helper -> helper.register(
                BuiltInRegistries.MENU.getKey(Registry.CUSTOM_CHEST.get()),
                (MenuScreens.ScreenConstructor<CustomChestContainer, TheftChestScreen>) TheftChestScreen::new
        ));
    }
}
