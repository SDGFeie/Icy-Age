package net.sdgfeie.icyage;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Identifier;

import net.sdgfeie.icyage.overlay.OverlayManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IcyAge implements ModInitializer {
	public static final String MOD_ID = "icy-age";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		IcyAgeConfig.init(MOD_ID, IcyAgeConfig.class);
		OverlayManager.register();

		if (IcyAgeConfig.alwaysSnow) {
			ServerWorldEvents.LOAD.register((server, world) -> {
				world.setWeather(0, -1, true, false);
			});
		}

		if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
			ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
				server.getPlayerManager().addToOperators(handler.player.getGameProfile());
			});
		}

	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
