package merlin1809.irisextension;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.projectile.FishingHook;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import merlin1809.irisextension.mixin.FishingHookMixin;
import merlin1809.irisextension.networking.DragonUniformsPayload;
import merlin1809.irisextension.networking.FishingUniformsPayload;

public class IrisExtension implements ModInitializer {
	public static final String MOD_ID = "iris-extension";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.clientboundPlay().register(DragonUniformsPayload.ID, DragonUniformsPayload.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(FishingUniformsPayload.ID, FishingUniformsPayload.CODEC);

		ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				if (!ServerPlayNetworking.canSend(player, FishingUniformsPayload.ID)) continue;
				
                FishingHook hook = player.fishing;
                if (hook == null || ((FishingHookMixin) hook).getTimeUntilHooked() <= 0) continue;

                float angle = ((FishingHookMixin) hook).getFishAngle() * (float) (Math.PI / 180.0);
                float dist = ((FishingHookMixin) hook).getTimeUntilHooked() * 0.1F;

                ServerPlayNetworking.send(player, new FishingUniformsPayload(
					Mth.sin(angle) * dist,
					(float) (Math.floor(hook.getY()) + 1.0 - hook.getY()),
					Mth.cos(angle) * dist
				));
            }
        });
	}
}