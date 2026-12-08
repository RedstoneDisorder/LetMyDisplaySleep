package redstonedisorder.displaysleep;

import net.fabricmc.api.ModInitializer;
import org.lwjgl.sdl.SDLHints;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.sdl.SDLHints.SDL_HINT_VIDEO_ALLOW_SCREENSAVER;

public class LetMyDisplaySleep implements ModInitializer {
	public static final String MOD_ID = "display-sleep";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		SDLHints.SDL_SetHint(SDL_HINT_VIDEO_ALLOW_SCREENSAVER, "1");
		LOGGER.info("Display Sleep loaded!");
	}
}