package zenovra.swordfight.net.other

import net.minecraft.core.component.DataComponents
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.level.Level
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.item.component.UseCooldown

class eisenportteleport(properties: Properties) : Item(
    properties.component(DataComponents.USE_COOLDOWN, UseCooldown(12f))
) {
    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResult {
        if (level !is ServerLevel || player !is ServerPlayer) return InteractionResult.SUCCESS
        return EisenportTeleportLogic.EisenportTeleportExecute(player, level)
    }
}