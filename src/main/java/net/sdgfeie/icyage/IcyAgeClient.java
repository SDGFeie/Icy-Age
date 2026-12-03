package net.sdgfeie.icyage;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.Sprite;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.util.Identifier;

public class IcyAgeClient implements ClientModInitializer {

	private static Sprite overlay_sprite;

	@Override
	public void onInitializeClient() {
		ClientPlayConnectionEvents.INIT.register((handler, client) -> {
			setOverlaySprite(new Identifier("block/ice"), client);
		});

	}


	public static void setOverlaySprite(Identifier id, MinecraftClient client) {
		overlay_sprite = client.getSpriteAtlas(PlayerScreenHandler.BLOCK_ATLAS_TEXTURE).apply(id);
	}

	public static Sprite getOverlaySprite() {
		return overlay_sprite;
	}
}
