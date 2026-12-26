package net.kinggregv.forceopengl.test;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;

/** Prints which graphics API the game really runs on; with the mod it must be OpenGL, in the menu and in a world. */
public final class BackendTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext ctx) {
		String backend = ctx.computeOnClient(mc -> RenderSystem.getDevice().getDeviceInfo().backendName());
		System.out.println("[opengl smoke test] running on " + backend);
		if (!FabricLoader.getInstance().isModLoaded("forceopengl")) return;
		check(backend.equals("OpenGL"), "running on " + backend);

		ctx.setScreen(() -> new VideoSettingsScreen(null, Minecraft.getInstance(), Minecraft.getInstance().options));
		ctx.waitTicks(5);
		ctx.runOnClient(mc -> {
			OptionsList list = null;
			for (GuiEventListener child : screen(mc).children()) if (child instanceof OptionsList l) list = l;
			AbstractWidget button = list.findOption(mc.options.preferredGraphicsBackend());
			check(!button.active, "the Graphics API button can be clicked");
			check(button.getMessage().getString().equals("Graphics API: OpenGL"), "the button says " + button.getMessage().getString());
			list.setScrollAmount(60);
		});
		ctx.waitTicks(2);
		ctx.takeScreenshot("video-settings");
		ctx.setScreen(() -> null);

		try (TestSingleplayerContext world = ctx.worldBuilder().create()) {
			ctx.waitTicks(40);
			ctx.takeScreenshot("world");
		}
		System.out.println("[opengl smoke test] OK");
	}

	private static Screen screen(Minecraft mc) {
		return mc.gui.screen();
	}

	private static void check(boolean ok, String problem) {
		if (!ok) throw new AssertionError(problem);
	}
}
