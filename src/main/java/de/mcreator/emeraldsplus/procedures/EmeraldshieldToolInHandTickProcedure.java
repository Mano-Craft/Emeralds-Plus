package de.mcreator.emeraldsplus.procedures;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class EmeraldshieldToolInHandTickProcedure {
	private static final Map<UUID, Long> LAST_AIRBORNE_BLOCK = new ConcurrentHashMap<>();
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity livingEntity))
			return;
		if (!livingEntity.isBlocking())
			return;

		ItemStack itemstack = livingEntity.getUseItem();
		if (itemstack.isEmpty())
			return;

		Holder<Enchantment> powerShield = entity.level().registryAccess()
				.lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ResourceKey.create(Registries.ENCHANTMENT,
						Identifier.parse("emeraldsplus:power_shield")));

		int level = EnchantmentHelper.getItemEnchantmentLevel(powerShield, itemstack);
		if (level <= 0)
			return;

UUID id = entity.getUUID();
long now = entity.level().getGameTime();

if (!entity.onGround()) {
    LAST_AIRBORNE_BLOCK.put(id, now);
} else {
    Long last = LAST_AIRBORNE_BLOCK.remove(id);
    if (last != null && now - last <= 2
            && entity instanceof ServerPlayer serverPlayer
            && entity.level() instanceof ServerLevel serverLevel) {
        AdvancementHolder advancement = serverLevel.getServer().getAdvancements()
                .get(Identifier.parse("emeraldsplus:feather_falling"));
        if (advancement != null)
            serverPlayer.getAdvancements().award(advancement, "feather_falling_0");
    }
}

entity.fallDistance = 0;
	}
}