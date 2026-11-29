package io.github.edwinmindcraft.origins.common.power;

import io.github.edwinmindcraft.apoli.api.power.factory.PowerFactory;
import io.github.edwinmindcraft.origins.api.origin.IOriginCallbackPower;
import io.github.edwinmindcraft.origins.common.compat.KubeJSBridge;
import io.github.edwinmindcraft.origins.common.power.configuration.KubeJSCallbackConfiguration;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

/**
 * Power that forwards its lifecycle to a KubeJS handler identified by {@link KubeJSCallbackConfiguration#key()}.<br>
 * Datapacks use it to attach pack logic to an origin without hardcoding origin ids in scripts.
 */
public class KubeJSCallbackPower extends PowerFactory<KubeJSCallbackConfiguration> implements IOriginCallbackPower<KubeJSCallbackConfiguration> {

	public KubeJSCallbackPower() {
		super(KubeJSCallbackConfiguration.CODEC, false);
	}

	@Override
	protected void onAdded(@NotNull KubeJSCallbackConfiguration configuration, @NotNull Entity entity) {
		KubeJSBridge.firePowerCallback(entity, configuration, "added");
	}

	@Override
	protected void onRemoved(@NotNull KubeJSCallbackConfiguration configuration, @NotNull Entity entity) {
		KubeJSBridge.firePowerCallback(entity, configuration, "removed");
	}

	@Override
	protected void onGained(@NotNull KubeJSCallbackConfiguration configuration, @NotNull Entity entity) {
		KubeJSBridge.firePowerCallback(entity, configuration, "gained");
	}

	@Override
	protected void onLost(@NotNull KubeJSCallbackConfiguration configuration, @NotNull Entity entity) {
		KubeJSBridge.firePowerCallback(entity, configuration, "lost");
	}

	@Override
	public void onChosen(@NotNull KubeJSCallbackConfiguration configuration, @NotNull Entity entity, boolean isOrb) {
		KubeJSBridge.firePowerCallback(entity, configuration, "chosen");
	}
}
