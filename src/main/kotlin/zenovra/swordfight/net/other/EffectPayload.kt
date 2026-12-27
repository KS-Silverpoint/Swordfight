package zenovra.swordfight.net.other

import com.mojang.serialization.Codec
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry
import net.fabricmc.fabric.api.attachment.v1.AttachmentType
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.resources.Identifier
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects

data class EffectPayload(val choice: Int) : CustomPacketPayload {
    override fun type() = TYPE

    companion object {
        val TYPE = CustomPacketPayload.Type<EffectPayload>(
            Identifier.fromNamespaceAndPath("swordfight", "effect")
        )
        val CODEC: StreamCodec<RegistryFriendlyByteBuf, EffectPayload> =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, EffectPayload::choice, ::EffectPayload)

        private val SELECTED: AttachmentType<Int> = AttachmentRegistry.createPersistent(
            Identifier.fromNamespaceAndPath("swordfight", "selected_effect"), Codec.INT
        )

        fun register() {
            PayloadTypeRegistry.serverboundPlay().register(TYPE, CODEC)

            ServerPlayNetworking.registerGlobalReceiver(TYPE) { payload, context ->
                context.player().setAttached(SELECTED, payload.choice)
            }

            ServerTickEvents.END_SERVER_TICK.register { server ->
                server.playerList.players.forEach { update(it) }
            }
        }

        private fun update(player: ServerPlayer) {
            val effects = listOf(
                MobEffects.HASTE, MobEffects.SPEED,
                MobEffects.STRENGTH, MobEffects.FIRE_RESISTANCE
            )
            val chosen = player.getAttached(SELECTED)?.let { effects.getOrNull(it) }
            val holding = player.isHolding(ModItems.Effect_Crystal)

            for (effect in effects) {
                val current = player.getEffect(effect)
                if (holding && effect == chosen) {
                    if (current == null || current.duration < 220) {
                        player.addEffect(MobEffectInstance(effect, 240, 0, true, false, true))
                    }
                } else if (current != null && current.isAmbient && current.duration <= 240) {
                    player.removeEffect(effect)
                }
            }
        }
    }
}