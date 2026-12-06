package merlin1809.irisextension;

import org.joml.Vector3f;

import merlin1809.irisextension.networking.DragonUniformsPayload;
import merlin1809.irisextension.networking.FishingUniformsPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;

public class IrisExtensionClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		if (FabricLoader.getInstance().isModLoaded("sereneseasons")) merlin1809.irisextension.Variables.isSereneSeasonsLoaded = true;
		if (FabricLoader.getInstance().isModLoaded("beltborne_lanterns")) merlin1809.irisextension.Variables.isBeltborneLanternsLoaded = true;

		ClientPlayNetworking.registerGlobalReceiver(DragonUniformsPayload.ID, (payload, context) -> context.client().execute(() -> {
            Variables.dragonAlive = payload.dragonAlive();
            Variables.firstdragonKilled = payload.firstDragonKilled();
            Variables.crystalsAmount = payload.crystalsAmount();
            Variables.playersCountDragon = payload.playerCount();
			Variables.dragonProgress = payload.progress();
         }));

		 ClientPlayNetworking.registerGlobalReceiver(FishingUniformsPayload.ID, (payload, context) -> context.client().execute(() -> {
            Variables.fishPos = new Vector3f(payload.x(), payload.y(), payload.z());
			Variables.fishLastTick = context.client().level.getGameTime();
         }));
	}
}