package rok.theft.platform.neoforge;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import rok.theft.Config;
import rok.theft.Theft;
import rok.theft.TheftPlatform;
import rok.theft.datagen.DataGenerator;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/10/2026
 */
@Mod(Theft.MOD_ID)
public final class TheftNeoForge {
    public TheftNeoForge(IEventBus modBus, ModContainer container) {
        container.registerConfig(net.neoforged.fml.config.ModConfig.Type.SYNCED, NeoForgeConfig.SPEC);
        NeoForgeRegistry.register(modBus);
        modBus.addListener(DataGenerator::onGatherData);
        NeoForgeNetwork.register(modBus);
        Theft.PLATFORM = new TheftPlatform() {
            @Override
            public void sendTheftTime(ServerPlayer player, int time) {
                NeoForgeNetwork.send(player, time);
            }

            @Override
            public Container getCuriosInventory(ServerPlayer player) {
                return Config.COMMON.STEAL_CURIOS_ITEMS.get() && ModList.get().isLoaded("curios")
                        ? CuriosTheftInventory.create(player)
                        : null;
            }

            @Override
            public void openTheftMenu(ServerPlayer player, MenuProvider provider, Container curiosInventory) {
                player.openMenu(new MenuProvider() {
                    @Override
                    public Component getDisplayName() {
                        return provider.getDisplayName();
                    }

                    @Override
                    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player menuPlayer) {
                        return provider.createMenu(id, inventory, menuPlayer);
                    }

                    @Override
                    public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
                        if (ModList.get().isLoaded("curios") && curiosInventory instanceof CuriosTheftInventory curios) {
                            buffer.writeVarInt(curios.getContainerSize());
                            for (CuriosTheftInventory.CurioSlotType type : curios.getSlotTypes()) {
                                buffer.writeUtf(type.identifier());
                                buffer.writeIdentifier(type.icon());
                            }
                        } else {
                            buffer.writeVarInt(0);
                        }
                    }
                });
            }

            @Override
            public void setForcedCrouching(ServerPlayer player, boolean forced) {
                player.setForcedPose(forced ? Pose.CROUCHING : null);
            }
        };
        NeoForge.EVENT_BUS.register(new NeoForgeEvents());
    }
}
