package io.github.edwinmindcraft.origins.common.power.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.edwinmindcraft.apoli.api.IDynamicFeatureConfiguration;
import io.github.edwinmindcraft.calio.api.network.CalioCodecHelper;

/**
 * Configuration of the {@code origins:kubejs_callback} power.
 *
 * @param key  Identifier handed to the KubeJS handler, e.g. {@code ribcage:chest_cavity}.
 * @param data Free-form payload passed to the KubeJS handler unchanged.
 */
public record KubeJSCallbackConfiguration(String key, String data) implements IDynamicFeatureConfiguration {
	public static final Codec<KubeJSCallbackConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		Codec.STRING.fieldOf("key").forGetter(KubeJSCallbackConfiguration::key),
		CalioCodecHelper.optionalField(Codec.STRING, "data", "").forGetter(KubeJSCallbackConfiguration::data)
	).apply(instance, KubeJSCallbackConfiguration::new));
}
