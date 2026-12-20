package rok.theft.platform.fabric.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rok.theft.Events;

@Mixin(ServerPlayer.class)
abstract class MixinPlayer {
    @Inject(method = "drop(Lnet/minecraft/world/item/ItemStack;ZLnet/minecraft/util/Prediction;)Lnet/minecraft/world/entity/item/ItemEntity;", at = @At("HEAD"), cancellable = true)
    private void theft$preventMissingDrop(ItemStack stack, boolean throwRandomly, Prediction prediction,
                                          CallbackInfoReturnable<ItemEntity> callback) {
        if (Events.cancelDrop(stack)) callback.setReturnValue(null);
    }
}
