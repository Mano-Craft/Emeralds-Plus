package de.mcreator.emeraldsplus.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;

import de.mcreator.emeraldsplus.procedures.MultiBreakProcedure;
import de.mcreator.emeraldsplus.procedures.LuckJobSiteBreakProcedure;
import de.mcreator.emeraldsplus.procedures.VeinMinerProcedure;
import de.mcreator.emeraldsplus.procedures.SmeltedProcedure;

public class EmeraldsItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1725, 8.5f, 0, 15, TagKey.create(Registries.ITEM, Identifier.parse("emeraldsplus:emerald_pickaxe_repair_items")));

	public EmeraldsItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 4.5f, -3f));
	}

	@Override
	public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
		boolean retval = super.mineBlock(itemstack, world, blockstate, pos, entity);
		MultiBreakProcedure.execute(world, pos, entity, itemstack);
		LuckJobSiteBreakProcedure.execute(world, pos, blockstate, entity, itemstack);
		VeinMinerProcedure.execute(world, pos, blockstate, entity, itemstack);
		SmeltedProcedure.execute(world, pos, blockstate, entity, itemstack);
		return retval;
	}


	@Override
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> componentConsumer, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, tooltipDisplay, componentConsumer, flag);
		componentConsumer.accept(Component.translatable("item.emeraldsplus.emeraldpickaxe.description_0"));
	}
}