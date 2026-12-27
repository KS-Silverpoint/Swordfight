package zenovra.swordfight.net.client

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.event.player.UseItemCallback
import net.minecraft.client.Minecraft
import net.minecraft.world.InteractionResult
import zenovra.swordfight.net.other.ModItems

object SwordFightClient : ClientModInitializer {
	override fun onInitializeClient() {
		UseItemCallback.EVENT.register(UseItemCallback { player, level, hand ->
			if (level.isClientSide && player.isShiftKeyDown && player.getItemInHand(hand).item === ModItems.Effect_Crystal) {
				Minecraft.getInstance().gui.setScreen(EffectCrystalGUI())
				InteractionResult.SUCCESS
			} else {
				InteractionResult.PASS
			}
		})
	}
}