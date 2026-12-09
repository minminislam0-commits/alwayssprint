package com.rkygamer.alwayssprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;

/**
 * Always Sprint: the moment you hold the forward key, you sprint.
 * Re-applies sprint every tick, so it comes back by itself after
 * hitting a block, getting hit, eating, blocking, etc.
 * Sneak (Shift) still cancels it, same as vanilla.
 */
public class AlwaysSprintClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(AlwaysSprintClient::onTick);
	}

	private static void onTick(Minecraft mc) {
		LocalPlayer player = mc.player;
		if (player == null) return;

		// only when moving forward
		if (!mc.options.keyUp.isDown()) return;

		// already sprinting, nothing to do
		if (player.isSprinting()) return;

		// same rules vanilla uses for sprinting
		if (player.isShiftKeyDown()) return;
		if (player.isUsingItem()) return;
		if (player.isPassenger()) return;
		if (player.isFallFlying()) return;
		if (player.horizontalCollision) return;
		if (player.hasEffect(MobEffects.BLINDNESS)) return;
		if (player.getFoodData().getFoodLevel() <= 6) return;

		player.setSprinting(true);
	}
}
