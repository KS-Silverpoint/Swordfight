package zenovra.swordfight.net.client


import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
import zenovra.swordfight.net.other.EffectPayload
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.resources.Identifier

class EffectCrystalGUI : Screen(Component.literal("Effect Crystal")) {
    private val choices = listOf(
        "Haste" to "haste",
        "Speed" to "speed",
        "Strength" to "strength",
        "Fire Res" to "fire_resistance",
    )

    private fun buttonY(i: Int) = height / 2 - 42 + i * 24

    override fun init() {
        choices.forEachIndexed { i, (name, _) ->
            addRenderableWidget(
                Button.builder(Component.literal(name)) {
                    ClientPlayNetworking.send(EffectPayload(i))
                }.bounds(width / 2 - 60, buttonY(i), 120, 20).build()
            )
        }
    }

    override fun extractRenderState(g: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        g.fill(width / 2 - 70, height / 2 - 70, width / 2 + 70, height / 2 + 60, 0xCC202020.toInt())
        super.extractRenderState(g, mouseX, mouseY, delta)
        g.centeredText(font, title, width / 2, height / 2 - 60, -1)

        // icons go after super so they're drawn over the buttons
        choices.forEachIndexed { i, (_, id) ->
            g.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                Identifier.withDefaultNamespace("mob_effect/$id"),
                width / 2 - 57, buttonY(i) + 1, 18, 18
            )
        }
    }
}