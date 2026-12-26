package net.kinggregv.forceopengl.mixin;

import net.minecraft.client.Options;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Greys out the Graphics API button, which does nothing while OpenGL is forced. */
@Mixin(VideoSettingsScreen.class)
abstract class VideoSettingsScreenMixin extends OptionsSubScreen {
	private VideoSettingsScreenMixin(Screen lastScreen, Options options, Component title) {
		super(lastScreen, options, title);
	}

	@Inject(method = "addOptions", at = @At("TAIL"))
	private void forceopengl$greyOut(CallbackInfo ci) {
		AbstractWidget button = list == null ? null : list.findOption(options.preferredGraphicsBackend());
		if (button == null) return;
		button.active = false;
		button.setMessage(CommonComponents.optionNameValue(Component.translatable("options.graphicsApi"), Component.literal("OpenGL")));
		button.setTooltip(Tooltip.create(Component.literal("OpenGL is forced by the Force OpenGL mod. Remove the mod to choose again.")));
	}
}
