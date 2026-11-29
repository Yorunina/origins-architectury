package io.github.edwinmindcraft.origins.api.event;

import com.google.common.collect.ImmutableMap;
import io.github.edwinmindcraft.origins.api.origin.Origin;
import io.github.edwinmindcraft.origins.api.origin.OriginLayer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;

import java.util.Map;

/**
 * Fired on the server when a player's origin for a layer actually changes.<br>
 * Choosing the same origin again, loading a save, synchronizing with the client or
 * reloading datapacks does not fire this event, so listeners can treat every call
 * as a real origin swap.
 */
public class OriginChangedEvent extends PlayerEvent {

	private final ResourceKey<OriginLayer> layer;
	private final ResourceKey<Origin> previousOrigin;
	private final ResourceKey<Origin> newOrigin;
	private final Map<ResourceKey<OriginLayer>, ResourceKey<Origin>> origins;
	private final boolean hadAllOriginsBefore;
	private final boolean hasAllOrigins;

	public OriginChangedEvent(Player player, ResourceKey<OriginLayer> layer, ResourceKey<Origin> previousOrigin, ResourceKey<Origin> newOrigin, Map<ResourceKey<OriginLayer>, ResourceKey<Origin>> origins, boolean hadAllOriginsBefore, boolean hasAllOrigins) {
		super(player);
		this.layer = layer;
		this.previousOrigin = previousOrigin;
		this.newOrigin = newOrigin;
		this.origins = ImmutableMap.copyOf(origins);
		this.hadAllOriginsBefore = hadAllOriginsBefore;
		this.hasAllOrigins = hasAllOrigins;
	}

	public ResourceKey<OriginLayer> getLayer() {
		return this.layer;
	}

	public ResourceKey<Origin> getPreviousOrigin() {
		return this.previousOrigin;
	}

	public ResourceKey<Origin> getNewOrigin() {
		return this.newOrigin;
	}

	public Map<ResourceKey<OriginLayer>, ResourceKey<Origin>> getOrigins() {
		return this.origins;
	}

	public boolean hadAllOriginsBefore() {
		return this.hadAllOriginsBefore;
	}

	public boolean hasAllOrigins() {
		return this.hasAllOrigins;
	}

	/**
	 * @return {@code true} when this change is the first time the player reaches a full origin selection.
	 */
	public boolean isFirstPick() {
		return !this.hadAllOriginsBefore && this.hasAllOrigins;
	}
}
