package io.github.edwinmindcraft.origins.common.power.configuration;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.edwinmindcraft.apoli.api.IDynamicFeatureConfiguration;
import io.github.edwinmindcraft.calio.api.network.CalioCodecHelper;

/**
 * Configuration of the {@code origins:kubejs_callback} power.
 *
 * @param key  Identifier handed to the KubeJS handler, e.g. {@code ribcage:chest_cavity}.
 * @param data Free-form JSON payload passed to the KubeJS handler unchanged.
 */
public record KubeJSCallbackConfiguration(String key, JsonElement data) implements IDynamicFeatureConfiguration {
	private static final Codec<JsonElement> JSON = Codec.PASSTHROUGH.xmap(
			dynamic -> dynamic.convert(JsonOps.INSTANCE).getValue(),
			json -> new Dynamic<>(JsonOps.INSTANCE, json)
	);

	public static final Codec<KubeJSCallbackConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.STRING.fieldOf("key").forGetter(KubeJSCallbackConfiguration::key),
			CalioCodecHelper.optionalField(JSON, "data", JsonNull.INSTANCE).forGetter(KubeJSCallbackConfiguration::data)
	).apply(instance, KubeJSCallbackConfiguration::new));
}

