package io.github.edwinmindcraft.origins.common.compat.kubejs.events;

import dev.latvian.mods.kubejs.event.EventJS;
import io.github.edwinmindcraft.origins.common.power.configuration.KubeJSCallbackConfiguration;
import net.minecraft.world.entity.Entity;

/**
 * KubeJS view of the {@code origins:kubejs_callback} power lifecycle.
 */
public class PowerCallbackJS extends EventJS {

	private final Entity entity;
	private final String key;
	private final String data;
	private final String trigger;

	public PowerCallbackJS(Entity entity, KubeJSCallbackConfiguration configuration, String trigger) {
		this.entity = entity;
		this.key = configuration.key();
		this.data = configuration.data();
		this.trigger = trigger;
	}

	/**
	 * @return The entity owning the power.
	 */
	public Entity getEntity() {
		return this.entity;
	}

	/**
	 * @return The handler key declared by the power, e.g. {@code ribcage:chest_cavity}.
	 */
	public String getKey() {
		return this.key;
	}

	/**
	 * @return The free-form payload declared by the power, empty when absent.
	 */
	public String getData() {
		return this.data;
	}

	/**
	 * @return One of {@code added}, {@code removed}, {@code gained}, {@code lost} or {@code chosen}.
	 */
	public String getTrigger() {
		return this.trigger;
	}
}
