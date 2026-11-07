package de.mcreator.emeraldsplus;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

	public static final SoundEvent INSTA_TREE = register("insta_tree");

	private static SoundEvent register(String name) {
		Identifier id = Identifier.fromNamespaceAndPath("emeraldsplus", name);
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
	}

	// Leere Methode, nur damit die Klasse beim Mod-Start geladen wird
	public static void init() {
	}
}