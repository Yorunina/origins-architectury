package io.github.edwinmindcraft.origins.common.compat;

import io.github.edwinmindcraft.origins.api.event.OriginChangedEvent;
import io.github.edwinmindcraft.origins.common.power.configuration.KubeJSCallbackConfiguration;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModList;

/**
 * Optional bridge towards the KubeJS integration of this mod.<br>
 * Every method is a no-op when KubeJS is not installed, so the mod keeps working standalone.
 */
public final class KubeJSBridge {

	private static final boolean LOADED = ModList.get().isLoaded("kubejs");

	private KubeJSBridge() {
	}

	public static boolean isLoaded() {
		return LOADED;
	}

	public static void initialize() {
		if (!LOADED)
			return;
		MinecraftForge.EVENT_BUS.addListener(KubeJSBridge::onOriginChanged);
	}

	private static void onOriginChanged(OriginChangedEvent event) {
		io.github.edwinmindcraft.origins.common.compat.kubejs.OriginsKubeJSPlugin.fireOriginChanged(event);
	}

	public static void firePowerCallback(Entity entity, KubeJSCallbackConfiguration configuration, String trigger) {
		if (!LOADED)
			return;
		io.github.edwinmindcraft.origins.common.compat.kubejs.OriginsKubeJSPlugin.firePowerCallback(entity, configuration, trigger);
	}
}
