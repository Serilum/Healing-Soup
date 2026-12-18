package com.serilum.healingsoup.events;

import com.serilum.healingsoup.config.ConfigHandler;
import com.serilum.healingsoup.items.SoupItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class SoupEvent {
	public static InteractionResultHolder<ItemStack> onPlayerInteract(Player player, Level level, InteractionHand hand) {
		ItemStack handstack = player.getItemInHand(hand);
		if (level.isClientSide) {
			return InteractionResultHolder.pass(handstack);
		}

		Item handitem = handstack.getItem();
		
		if (handitem.equals(Items.MUSHROOM_STEW) || SoupItems.soups.contains(handitem)) {
			ItemStack bowl = new ItemStack(Items.BOWL, 1);
			
			FoodData stats = player.getFoodData();
			if (player.getHealth() == player.getMaxHealth()) {
				if (stats.getFoodLevel() == 20) {
					return InteractionResultHolder.pass(handstack);
				}	

				int food = stats.getFoodLevel() + ConfigHandler.soupHalfHeartHealAmount;

				stats.setFoodLevel(Math.min(food, 20));
			}
			else {
				int health = (int) (player.getHealth() + ConfigHandler.soupHalfHeartHealAmount);

				player.setHealth(Math.min(health, player.getMaxHealth()));
			}
			
			player.setItemInHand(hand, ItemUtils.createFilledResult(handstack, player, bowl));
			return InteractionResultHolder.fail(handstack);
		}

		return InteractionResultHolder.pass(handstack);
	}
}