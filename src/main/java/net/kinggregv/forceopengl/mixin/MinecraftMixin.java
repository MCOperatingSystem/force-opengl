package net.kinggregv.forceopengl.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.PreferredGraphicsApi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Acts as if the launcher had passed "--graphicsBackend opengl", whatever it passed. The game then
 * doesn't check for Vulkan at all (26.2 and 26.3 do on the Default setting) and leaves the player's
 * own Graphics API setting alone.
 */
@Mixin(Minecraft.class)
abstract class MinecraftMixin {
	@ModifyExpressionValue(method = "<init>", at = @At(value = "FIELD",
			target = "Lnet/minecraft/client/main/GameConfig$GameData;forcedGraphicsApi:Lnet/minecraft/client/PreferredGraphicsApi;"))
	private PreferredGraphicsApi forceopengl$forceOpenGl(PreferredGraphicsApi launchArgument) {
		return PreferredGraphicsApi.OPENGL;
	}
}
