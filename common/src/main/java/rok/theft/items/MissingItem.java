package rok.theft.items;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TooltipDisplay;
import rok.theft.Constants;
import rok.theft.utils.TimeFrame;

import java.util.function.Consumer;

/*
 * @author Rok, Pedro Lucas N M Machado created on 24/08/2022
 */
public class MissingItem extends Item {
	public MissingItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public Component getName(ItemStack pStack) {
		return super.getName(pStack);
	}

	@Override
	public void appendHoverText(ItemStack pStack, Item.TooltipContext pContext, TooltipDisplay pTooltipDisplay, Consumer<Component> pTooltipAdder, TooltipFlag pFlag) {
		var stolenTime = pStack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();

		if (!stolenTime.contains(Constants.STOLEN_TIME_NBT)) {
			return;
		}

		long time = System.currentTimeMillis() - stolenTime.getLongOr(Constants.STOLEN_TIME_NBT, 0L);
		String formattedTime = new TimeFrame(time).getFormatedDiscursive();
		pTooltipAdder.accept(Component.translatable("item.theft.missing.lore.1", formattedTime));
		pTooltipAdder.accept(Component.translatable("item.theft.missing.lore.2"));
	}
}
