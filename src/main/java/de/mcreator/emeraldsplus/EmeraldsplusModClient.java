package de.mcreator.emeraldsplus;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.world.item.Items;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import de.mcreator.emeraldsplus.client.renderer.EmeraldShieldRenderer;

@Environment(EnvType.CLIENT)
public class EmeraldsplusModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Start of user code block mod constructor
		Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, 
		EmeraldShieldRenderer.ID, EmeraldShieldRenderer.Unbaked.MAP_CODEC);
		// End of user code block mod constructor
		// Start of user code block mod init
		// End of user code block mod init
	}
	// Start of user code block mod methods
	// End of user code block mod methods
}