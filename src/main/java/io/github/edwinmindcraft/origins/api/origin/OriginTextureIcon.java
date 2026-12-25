package io.github.edwinmindcraft.origins.api.origin;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

import java.util.Optional;

public record OriginTextureIcon(
		ResourceLocation texture,
		int u,
		int v,
		int regionWidth,
		int regionHeight,
		int textureWidth,
		int textureHeight
) {
	public static final int DEFAULT_SIZE = 16;

	public static final Codec<OriginTextureIcon> CODEC = RecordCodecBuilder.<RawIcon>create(instance -> instance.group(
			ResourceLocation.CODEC.fieldOf("texture").forGetter(RawIcon::texture),
			Codec.INT.optionalFieldOf("u", 0).forGetter(RawIcon::u),
			Codec.INT.optionalFieldOf("v", 0).forGetter(RawIcon::v),
			Codec.INT.optionalFieldOf("region_width", DEFAULT_SIZE).forGetter(RawIcon::regionWidth),
			Codec.INT.optionalFieldOf("region_height", DEFAULT_SIZE).forGetter(RawIcon::regionHeight),
			Codec.INT.optionalFieldOf("texture_width").forGetter(RawIcon::textureWidth),
			Codec.INT.optionalFieldOf("texture_height").forGetter(RawIcon::textureHeight)
	).apply(instance, RawIcon::new)).flatXmap(
			raw -> {
				int tw = raw.textureWidth().orElse(raw.regionWidth());
				int th = raw.textureHeight().orElse(raw.regionHeight());
				if (raw.regionWidth() <= 0) {
					return DataResult.error(() -> "Origin texture icon region_width must be positive, got " + raw.regionWidth());
				}
				if (raw.regionHeight() <= 0) {
					return DataResult.error(() -> "Origin texture icon region_height must be positive, got " + raw.regionHeight());
				}
				if (tw <= 0) {
					return DataResult.error(() -> "Origin texture icon texture_width must be positive, got " + tw);
				}
				if (th <= 0) {
					return DataResult.error(() -> "Origin texture icon texture_height must be positive, got " + th);
				}
				return DataResult.success(new OriginTextureIcon(raw.texture(), raw.u(), raw.v(), raw.regionWidth(), raw.regionHeight(), tw, th));
			},
			icon -> DataResult.success(new RawIcon(
					icon.texture(),
					icon.u(),
					icon.v(),
					icon.regionWidth(),
					icon.regionHeight(),
					Optional.of(icon.textureWidth()),
					Optional.of(icon.textureHeight())
			))
	);

	private record RawIcon(
			ResourceLocation texture,
			int u,
			int v,
			int regionWidth,
			int regionHeight,
			Optional<Integer> textureWidth,
			Optional<Integer> textureHeight
	) {}

	public OriginTextureIcon {
		if (texture == null) {
			throw new IllegalArgumentException("Origin texture icon location must not be null");
		}
		if (regionWidth <= 0) {
			throw new IllegalArgumentException("Origin texture icon region_width must be positive, got " + regionWidth);
		}
		if (regionHeight <= 0) {
			throw new IllegalArgumentException("Origin texture icon region_height must be positive, got " + regionHeight);
		}
		if (textureWidth <= 0) {
			throw new IllegalArgumentException("Origin texture icon texture_width must be positive, got " + textureWidth);
		}
		if (textureHeight <= 0) {
			throw new IllegalArgumentException("Origin texture icon texture_height must be positive, got " + textureHeight);
		}
	}

	public static OriginTextureIcon fullTexture(ResourceLocation texture) {
		return new OriginTextureIcon(texture, 0, 0, DEFAULT_SIZE, DEFAULT_SIZE, DEFAULT_SIZE, DEFAULT_SIZE);
	}

	public static OriginTextureIcon fromJson(JsonObject object) throws JsonParseException {
		String textureStr = GsonHelper.getAsString(object, "texture");
		ResourceLocation texture = ResourceLocation.tryParse(textureStr);
		if (texture == null) {
			throw new JsonParseException("Invalid texture ResourceLocation in origin icon: " + textureStr);
		}
		int u = GsonHelper.getAsInt(object, "u", 0);
		int v = GsonHelper.getAsInt(object, "v", 0);
		int regionWidth = GsonHelper.getAsInt(object, "region_width", DEFAULT_SIZE);
		int regionHeight = GsonHelper.getAsInt(object, "region_height", DEFAULT_SIZE);
		int textureWidth = GsonHelper.getAsInt(object, "texture_width", regionWidth);
		int textureHeight = GsonHelper.getAsInt(object, "texture_height", regionHeight);
		try {
			return new OriginTextureIcon(texture, u, v, regionWidth, regionHeight, textureWidth, textureHeight);
		} catch (IllegalArgumentException e) {
			throw new JsonParseException(e.getMessage(), e);
		}
	}

	public JsonObject toJson() {
		JsonObject root = new JsonObject();
		root.addProperty("texture", this.texture.toString());
		if (this.u != 0) {
			root.addProperty("u", this.u);
		}
		if (this.v != 0) {
			root.addProperty("v", this.v);
		}
		if (this.regionWidth != DEFAULT_SIZE || this.textureWidth != DEFAULT_SIZE) {
			root.addProperty("region_width", this.regionWidth);
		}
		if (this.regionHeight != DEFAULT_SIZE || this.textureHeight != DEFAULT_SIZE) {
			root.addProperty("region_height", this.regionHeight);
		}
		if (this.textureWidth != this.regionWidth) {
			root.addProperty("texture_width", this.textureWidth);
		}
		if (this.textureHeight != this.regionHeight) {
			root.addProperty("texture_height", this.textureHeight);
		}
		return root;
	}
}
