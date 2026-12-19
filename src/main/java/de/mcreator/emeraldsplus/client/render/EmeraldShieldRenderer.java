package de.mcreator.emeraldsplus.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import java.util.Objects;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

/**
 * Zeichnet den Smaragdschild wie den Vanilla-Schild (3D-Modell + Banner),
 * aber mit eigener Textur. Vorlage: net.minecraft.client.renderer.special.ShieldSpecialRenderer
 */
@Environment(EnvType.CLIENT)
public class EmeraldShieldRenderer implements SpecialModelRenderer<DataComponentMap> {
	// Name, unter dem der Renderer registriert wird (wird in items/emeraldshield.json benutzt)
	public static final Identifier ID = Identifier.fromNamespaceAndPath("emeraldsplus", "emerald_shield");

	// Texturen: assets/emeraldsplus/textures/entity/shield/emerald_base.png und emerald_base_nopattern.png
	private static final SpriteId BASE = new SpriteId(Sheets.SHIELD_SHEET, Identifier.fromNamespaceAndPath("emeraldsplus", "entity/shield/emerald_base"));
	private static final SpriteId BASE_NO_PATTERN = new SpriteId(Sheets.SHIELD_SHEET, Identifier.fromNamespaceAndPath("emeraldsplus", "entity/shield/emerald_base_nopattern"));

	private final SpriteGetter sprites;
	private final ShieldModel model;

	public EmeraldShieldRenderer(SpriteGetter sprites, ShieldModel model) {
		this.sprites = sprites;
		this.model = model;
	}

	@Override
	public @Nullable DataComponentMap extractArgument(ItemStack stack) {
		return stack.immutableComponents();
	}

	@Override
	public void submit(@Nullable DataComponentMap components, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
		BannerPatternLayers patterns = components != null ? components.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY) : BannerPatternLayers.EMPTY;
		DyeColor baseColor = components != null ? components.get(DataComponents.BASE_COLOR) : null;
		boolean hasPatterns = !patterns.layers().isEmpty() || baseColor != null;
		SpriteId base = hasPatterns ? BASE : BASE_NO_PATTERN;

		// 1. Schild selbst (ohne Banner bekommt er den Glanz direkt mit)
		if (hasFoil && !hasPatterns) {
			submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entitySolidGlint(base.atlasLocation()), lightCoords, overlayCoords, -1, this.sprites.get(base), outlineColor);
		} else {
			submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, lightCoords, overlayCoords, -1, base, this.sprites, outlineColor);
		}
		// 2. Banner darüber
		if (hasPatterns) {
			BannerRenderer.submitPatterns(this.sprites, poseStack, submitNodeCollector, lightCoords, overlayCoords, this.model, Unit.INSTANCE, false,
					Objects.requireNonNullElse(baseColor, DyeColor.WHITE), patterns);
			// 3. Verzauberungs-Glanz über dem Banner
			if (hasFoil) {
				submitNodeCollector.order(patterns.layers().size() + 2).submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.patternedShieldGlint(), lightCoords, overlayCoords, -1, this.sprites.get(base), 0);
			}
		}
	}

	@Override
	public void getExtents(Consumer<Vector3fc> output) {
		this.model.root().getExtentsForGui(new PoseStack(), output);
	}

	@Environment(EnvType.CLIENT)
	public record Unbaked() implements SpecialModelRenderer.Unbaked<DataComponentMap> {
		public static final Unbaked INSTANCE = new Unbaked();
		public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

		@Override
		public MapCodec<Unbaked> type() {
			return MAP_CODEC;
		}

		@Override
		public EmeraldShieldRenderer bake(SpecialModelRenderer.BakingContext context) {
			return new EmeraldShieldRenderer(context.sprites(), new ShieldModel(context.entityModelSet().bakeLayer(ModelLayers.SHIELD)));
		}
	}
}