package io.github.edwinmindcraft.origins.common.compat.kubejs.events;

import dev.latvian.mods.kubejs.event.EventJS;
import io.github.edwinmindcraft.origins.api.event.OriginChangedEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * KubeJS view of {@link OriginChangedEvent}.<br>
 * All identifiers are plain strings so scripts never need to touch registry keys.
 */
public class OriginChangedJS extends EventJS {

	private final Player player;
	private final String layer;
	private final String previousOrigin;
	private final String origin;
	private final Map<String, String> origins;
	private final boolean firstPick;
	private final boolean allOriginsChosen;

	public OriginChangedJS(OriginChangedEvent event) {
		this.player = event.getEntity();
		this.layer = event.getLayer().location().toString();
		this.previousOrigin = event.getPreviousOrigin() == null ? "" : event.getPreviousOrigin().location().toString();
		this.origin = event.getNewOrigin().location().toString();
		Map<String, String> map = new LinkedHashMap<>();
		event.getOrigins().forEach((layerKey, originKey) -> map.put(layerKey.location().toString(), originKey.location().toString()));
		this.origins = map;
		this.firstPick = event.isFirstPick();
		this.allOriginsChosen = event.hasAllOrigins();
	}

	/**
	 * @return The player whose origin changed.
	 */
	public Player getPlayer() {
		return this.player;
	}

	/**
	 * @return Id of the origin layer that changed.
	 */
	public String getLayer() {
		return this.layer;
	}

	/**
	 * @return The origin the layer had before, empty when the layer was unset.
	 */
	public String getPreviousOrigin() {
		return this.previousOrigin;
	}

	/**
	 * @return The newly assigned origin id.
	 */
	public String getOrigin() {
		return this.origin;
	}

	/**
	 * @return Every layer to origin assignment of the player after the change, keyed by layer id.
	 */
	public Map<String, String> getOrigins() {
		return this.origins;
	}

	/**
	 * @return {@code true} when this change completes the player's first full origin selection.
	 */
	public boolean isFirstPick() {
		return this.firstPick;
	}

	/**
	 * @return {@code true} when every layer now has an origin.
	 */
	public boolean hasAllOrigins() {
		return this.allOriginsChosen;
	}

	public boolean hasOrigin(String layer) {
		ResourceLocation id = ResourceLocation.tryParse(layer);
		return id != null && this.origins.containsKey(id.toString());
	}
}
