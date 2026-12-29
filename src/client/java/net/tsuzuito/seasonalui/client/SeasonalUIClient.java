package net.tsuzuito.seasonalui.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SeasonalUIClient implements ClientModInitializer {

	public static final String MOD_ID = "seasonalui";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(SnowParticleManager::tick);
//		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
//			SeasonManager.onPlayerJoin();
//		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}