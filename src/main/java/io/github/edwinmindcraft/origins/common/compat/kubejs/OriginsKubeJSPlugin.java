package io.github.edwinmindcraft.origins.common.compat.kubejs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import io.github.edwinmindcraft.origins.api.OriginsAPI;
import io.github.edwinmindcraft.origins.api.event.OriginChangedEvent;
import io.github.edwinmindcraft.origins.common.compat.kubejs.events.OriginChangedJS;
import io.github.edwinmindcraft.origins.common.compat.kubejs.events.PowerCallbackJS;
import io.github.edwinmindcraft.origins.common.power.configuration.KubeJSCallbackConfiguration;
import net.minecraft.world.entity.Entity;

/**
 * KubeJS integration: exposes origin changes and the {@code origins:kubejs_callback} power to scripts.<br>
 * Loaded through {@code kubejs.plugins.txt}, so it is inert when KubeJS is absent.
 */
public class OriginsKubeJSPlugin extends KubeJSPlugin {

	public static final EventGroup GROUP = EventGroup.of("OriginsEvents");

	public static final EventHandler ORIGIN_CHANGED = GROUP.server("originChanged", () -> OriginChangedJS.class);
	public static final EventHandler POWER_CALLBACK = GROUP.server("powerCallback", () -> PowerCallbackJS.class);

	@Override
	public void registerEvents() {
		GROUP.register();
	}

	@Override
	public void registerBindings(BindingsEvent event) {
		event.add("OriginsApi", OriginsAPI.class);
	}

	public static void fireOriginChanged(OriginChangedEvent event) {
		try {
			ORIGIN_CHANGED.post(new OriginChangedJS(event));
		} catch (Exception error) {
			io.github.apace100.origins.Origins.LOGGER.error("Failed to post KubeJS originChanged event", error);
		}
	}

	public static void firePowerCallback(Entity entity, KubeJSCallbackConfiguration configuration, String trigger) {
		try {
			POWER_CALLBACK.post(new PowerCallbackJS(entity, configuration, trigger));
		} catch (Exception error) {
			io.github.apace100.origins.Origins.LOGGER.error("Failed to post KubeJS powerCallback event for {}", configuration.key(), error);
		}
	}
}
