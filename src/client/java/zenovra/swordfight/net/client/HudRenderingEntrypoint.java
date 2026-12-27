package zenovra.swordfight.net.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.UseCooldown;

import static java.awt.SystemColor.text;


public class HudRenderingEntrypoint implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath("swordfight", "before_chat"),
                HudRenderingEntrypoint::extract
        );
    }

    private static void extract(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;

        ItemStack stack = client.player.getMainHandItem();
        if (stack.isEmpty()) return;

        float percent = client.player.getCooldowns().getCooldownPercent(stack, 0.0f);

        if (percent <= 0) return;

        String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();

        int totalTicks = switch (id) {
            // swords
            case "bane_of_the_void" -> 20;
            case "bad_omens_wrath" -> 240;
            case "prismatic_blade" -> 20;
            case "heavens_wrath" -> 40;
            case "echo_of_the_void" -> 100;
            case "sams_sword" -> 100;
            // items
            case "orb_of_eisenport" -> 240;

            default -> 0;
        };
        int ticksLeft = Math.round(percent * totalTicks);
        float secsLeft = ticksLeft / 20f;
        String text = String.format("%.1fs", secsLeft);

        int screenW = client.getWindow().getGuiScaledWidth();
        int screenH = client.getWindow().getGuiScaledHeight();

        int x = (screenW - client.font.width(text)) / 2;
        int y = screenH - 50;

        graphics.text(client.font, text, x, y, 0xFFFFFFFF, true);

    }

}