package io.github.edwinmindcraft.origins.client;

import com.mojang.blaze3d.systems.RenderSystem;
import io.github.edwinmindcraft.origins.api.origin.Origin;
import io.github.edwinmindcraft.origins.api.origin.OriginTextureIcon;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Optional;

@OnlyIn(Dist.CLIENT)
public final class OriginIconRenderer {
	public static final int ICON_SIZE = 16;

	private OriginIconRenderer() {}

	public static void render(GuiGraphics graphics, Origin origin, int x, int y) {
		if (!renderTextureIcon(graphics, origin, x, y)) {
			ItemStack icon = origin.getIcon();
			graphics.renderItem(icon, x, y);
		}
	}

	public static boolean renderTextureIcon(GuiGraphics graphics, Origin origin, int x, int y) {
		return renderTextureIcon(graphics, origin, x, y, ICON_SIZE, ICON_SIZE);
	}

	public static boolean renderTextureIcon(GuiGraphics graphics, Origin origin, int x, int y, int width, int height) {
		Optional<OriginTextureIcon> optional = origin.getTextureIcon();
		if (optional.isEmpty()) {
			return false;
		}
		OriginTextureIcon icon = optional.get();
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
		graphics.blit(
				icon.texture(),
				x, y,
				width, height,
				(float) icon.u(), (float) icon.v(),
				icon.regionWidth(), icon.regionHeight(),
				icon.textureWidth(), icon.textureHeight()
		);
		return true;
	}
}
