package net.kinggregv.forceopengl.mixin;

//? if >=26.3 {
import com.mojang.renderpearl.api.device.GpuBackend;
import com.mojang.renderpearl.backend.opengl.GlBackend;
//?} else {
/*import com.mojang.blaze3d.opengl.GlBackend;
import com.mojang.blaze3d.systems.GpuBackend;
*///?}
import net.minecraft.client.PreferredGraphicsApi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The game starts with the first of these that works: OpenGL is the only one it gets. */
@Mixin(PreferredGraphicsApi.class)
abstract class PreferredGraphicsApiMixin {
	@Inject(method = "getBackendsToTry", at = @At("HEAD"), cancellable = true)
	private void forceopengl$onlyOpenGl(CallbackInfoReturnable<GpuBackend[]> cir) {
		cir.setReturnValue(new GpuBackend[] {new GlBackend()});
	}
}
