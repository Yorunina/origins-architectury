package io.github.apace100.origins.mixin;

import io.github.apace100.origins.screen.ChooseOriginScreen;
import io.github.edwinmindcraft.origins.api.origin.Origin;
import io.github.edwinmindcraft.origins.client.OriginIconRenderer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Soft compatibility for AltOriginGUI's {@code ChooseOriginScreenMixin#renderOriginChoicesBox},
 * which directly calls {@code graphics.renderItem(origin.getIcon(), x + 5, y + 5)}.
 * Applied only when {@code altorigingui} is present (guarded by {@link OriginsMixinPlugin})
 * at higher priority so it runs after AltOriginGUI merges {@code renderOriginChoicesBox}.
 */
@Mixin(value = ChooseOriginScreen.class, priority = 1500)
public class AltOriginGuiCompatMixin {
	@Unique
	private Origin origins$pendingAltGuiOrigin;

	@Redirect(
			method = "renderOriginChoicesBox(Lnet/minecraft/client/gui/GuiGraphics;IIF)V",
			at = @At(
					value = "INVOKE",
					target = "Lio/github/edwinmindcraft/origins/api/origin/Origin;getIcon()Lnet/minecraft/world/item/ItemStack;"
			),
			remap = false,
			require = 0
	)
	private ItemStack origins$captureAltGuiOrigin(Origin origin) {
		this.origins$pendingAltGuiOrigin = origin;
		return origin.getIcon();
	}

	@Redirect(
			method = "renderOriginChoicesBox(Lnet/minecraft/client/gui/GuiGraphics;IIF)V",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;II)V",
					remap = true
			),
			remap = false,
			require = 0
	)
	private void origins$renderAltGuiOriginIcon(GuiGraphics graphics, ItemStack stack, int x, int y) {
		Origin origin = this.origins$pendingAltGuiOrigin;
		this.origins$pendingAltGuiOrigin = null;
		if (origin != null && OriginIconRenderer.renderTextureIcon(graphics, origin, x, y)) {
			return;
		}
		graphics.renderItem(stack, x, y);
	}
}
