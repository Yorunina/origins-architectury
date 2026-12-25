package io.github.edwinmindcraft.origins.api.origin;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OriginTextureIconTest {

	@Test
	void parsesMinimalFullTexture() {
		JsonObject json = JsonParser.parseString("{\"texture\":\"kubejs:textures/gui/origin/buried.png\"}").getAsJsonObject();
		OriginTextureIcon icon = OriginTextureIcon.fromJson(json);

		assertEquals(new ResourceLocation("kubejs", "textures/gui/origin/buried.png"), icon.texture());
		assertEquals(0, icon.u());
		assertEquals(0, icon.v());
		assertEquals(16, icon.regionWidth());
		assertEquals(16, icon.regionHeight());
		assertEquals(16, icon.textureWidth());
		assertEquals(16, icon.textureHeight());
	}

	@Test
	void parsesSpriteSheetSliceAndDefaultsTextureSizeToRegionSize() {
		JsonObject slice = JsonParser.parseString("""
				{
				  "texture": "kubejs:textures/gui/origin_icons.png",
				  "u": 32,
				  "v": 64,
				  "region_width": 32,
				  "region_height": 32,
				  "texture_width": 256,
				  "texture_height": 128
				}
				""").getAsJsonObject();
		OriginTextureIcon icon = OriginTextureIcon.fromJson(slice);
		assertEquals(32, icon.u());
		assertEquals(64, icon.v());
		assertEquals(32, icon.regionWidth());
		assertEquals(32, icon.regionHeight());
		assertEquals(256, icon.textureWidth());
		assertEquals(128, icon.textureHeight());

		JsonObject regionOnly = JsonParser.parseString("""
				{
				  "texture": "kubejs:textures/gui/origin/hires.png",
				  "region_width": 64,
				  "region_height": 64
				}
				""").getAsJsonObject();
		OriginTextureIcon hires = OriginTextureIcon.fromJson(regionOnly);
		assertEquals(64, hires.regionWidth());
		assertEquals(64, hires.regionHeight());
		assertEquals(64, hires.textureWidth());
		assertEquals(64, hires.textureHeight());
	}

	@Test
	void rejectsInvalidTextureAndNonPositiveDimensions() {
		JsonObject badLoc = JsonParser.parseString("{\"texture\":\"NOT A VALID LOC!!\"}").getAsJsonObject();
		assertThrows(JsonParseException.class, () -> OriginTextureIcon.fromJson(badLoc));

		JsonObject zeroWidth = JsonParser.parseString("{\"texture\":\"kubejs:textures/gui/a.png\",\"region_width\":0}").getAsJsonObject();
		assertThrows(JsonParseException.class, () -> OriginTextureIcon.fromJson(zeroWidth));

		JsonObject negTex = JsonParser.parseString("{\"texture\":\"kubejs:textures/gui/a.png\",\"texture_height\":-16}").getAsJsonObject();
		assertThrows(JsonParseException.class, () -> OriginTextureIcon.fromJson(negTex));
	}

	@Test
	void codecRoundTripsThroughJsonAndNbt() {
		OriginTextureIcon original = new OriginTextureIcon(
				new ResourceLocation("kubejs", "textures/gui/origin_icons.png"),
				16, 32, 32, 32, 256, 256
		);

		Tag nbt = OriginTextureIcon.CODEC.encodeStart(NbtOps.INSTANCE, original).result().orElseThrow();
		OriginTextureIcon fromNbt = OriginTextureIcon.CODEC.parse(NbtOps.INSTANCE, nbt).result().orElseThrow();
		assertEquals(original, fromNbt);

		var json = OriginTextureIcon.CODEC.encodeStart(JsonOps.INSTANCE, original).result().orElseThrow();
		OriginTextureIcon fromJson = OriginTextureIcon.CODEC.parse(JsonOps.INSTANCE, json).result().orElseThrow();
		assertEquals(original, fromJson);

		OriginTextureIcon fromToJson = OriginTextureIcon.fromJson(original.toJson());
		assertEquals(original, fromToJson);

		DataResult<OriginTextureIcon> badCodec = OriginTextureIcon.CODEC.parse(
				JsonOps.INSTANCE,
				JsonParser.parseString("{\"texture\":\"kubejs:textures/gui/a.png\",\"texture_width\":0}")
		);
		assertTrue(badCodec.error().isPresent());
	}
}
