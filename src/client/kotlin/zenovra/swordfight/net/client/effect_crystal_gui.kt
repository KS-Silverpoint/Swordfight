package zenovra.swordfight.net.client


import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
import zenovra.swordfight.net.other.EffectPayload
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.resources.Identifier
import net.minecraft.client.gui.components.Tooltip

class EffectCrystalGUI : Screen(Component.literal("Effect Crystal")) {
    private val choices = listOf(
        "Haste" to "haste",
        "Speed" to "speed",
        "Strength" to "strength",
        "Fire Resistance" to "fire_resistance"
    )

    // 2x2 grid
    private fun buttonX(i: Int) = width / 2 - 26 + (i % 2) * 28
    private fun buttonY(i: Int) = height / 2 - 20 + (i / 2) * 28

    override fun init() {
        choices.forEachIndexed { i, (name, _) ->
            addRenderableWidget(
                Button.builder(Component.empty()) {
                    ClientPlayNetworking.send(EffectPayload(i))
                }
                    .bounds(buttonX(i), buttonY(i), 24, 24)
                    .tooltip(Tooltip.create(Component.literal(name)))
                    .build()
            )
        }
    }

    override fun extractRenderState(g: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        // vanilla panel, stretched to fit
        g.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            Identifier.withDefaultNamespace("recipe_book/overlay_recipe"),
            width / 2 - 50, height / 2 - 42, 100, 84
        )
        super.extractRenderState(g, mouseX, mouseY, delta)
        // dark grey text with no shadow, like the inventory
        g.text(font, title, width / 2 - font.width(title) / 2, height / 2 - 34, 0xFF404040.toInt(), false)

        choices.forEachIndexed { i, (_, id) ->
            g.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                Identifier.withDefaultNamespace("mob_effect/$id"),
                buttonX(i) + 3, buttonY(i) + 3, 18, 18
            )
        }
    }
}