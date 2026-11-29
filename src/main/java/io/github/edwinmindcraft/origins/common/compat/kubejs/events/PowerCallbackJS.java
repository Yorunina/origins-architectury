package io.github.edwinmindcraft.origins.common.compat.kubejs.events;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.latvian.mods.kubejs.event.EventJS;
import io.github.edwinmindcraft.origins.common.power.configuration.KubeJSCallbackConfiguration;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * KubeJS view of the {@code origins:kubejs_callback} power lifecycle.
 */
public class PowerCallbackJS extends EventJS {

	private final Entity entity;
	private final String key;
	private final Object data;
	private final String trigger;

	public PowerCallbackJS(Entity entity, KubeJSCallbackConfiguration configuration, String trigger) {
		this.entity = entity;
		this.key = configuration.key();
		this.data = toKubeJS(configuration.data());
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
	 * @return The JSON payload as a KubeJS-friendly map, list, primitive or null.
	 */
	public Object getData() {
		return this.data;
	}

	/**
	 * @return One of {@code added}, {@code removed}, {@code gained}, {@code lost} or {@code chosen}.
	 */
	public String getTrigger() {
		return this.trigger;
	}

	private static Object toKubeJS(JsonElement element) {
		if (element == null || element.isJsonNull())
			return null;
		if (element.isJsonObject()) {
			Map<String, Object> result = new LinkedHashMap<>();
			JsonObject object = element.getAsJsonObject();
			object.entrySet().forEach(entry -> result.put(entry.getKey(), toKubeJS(entry.getValue())));
			return result;
		}
		if (element.isJsonArray()) {
			List<Object> result = new ArrayList<>();
			JsonArray array = element.getAsJsonArray();
			array.forEach(value -> result.add(toKubeJS(value)));
			return result;
		}
		JsonPrimitive primitive = element.getAsJsonPrimitive();
		if (primitive.isBoolean())
			return primitive.getAsBoolean();
		if (primitive.isNumber())
			return primitive.getAsNumber();
		return primitive.getAsString();
	}
}
