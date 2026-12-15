package net.mark.hudsprintindicator;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.GameType;

public class HUDSprintIndicatorClient implements ClientModInitializer {
    public static final String MOD_ID = "hud-sprint-indicator";
    public static ModConfig config;

    @Override
    public void onInitializeClient() {
        AutoConfig.register(ModConfig.class, GsonConfigSerializer::new);
        config = AutoConfig.getConfigHolder(ModConfig.class).getConfig();

        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CROSSHAIR,
                Identifier.fromNamespaceAndPath(MOD_ID, "sprint-indicator"),
                HUDSprintIndicatorClient::renderIndicator
        );
    }


    private static void renderIndicator(GuiGraphicsExtractor graphicsExtractor, DeltaTracker tracker) {
        Minecraft minecraft = Minecraft.getInstance();

        if (!shouldRender(minecraft)) return;

        int x = ((graphicsExtractor.guiWidth() - 15) / 2 + 8) + config.positionModification.offsetX;
        int y = ((graphicsExtractor.guiHeight() - 15) / 2 + 13) + config.positionModification.offsetY;

        String text = minecraft.options.keySprint.isDown() ? config.textWhenSprinting : config.textWhenNotSprinting;

        graphicsExtractor.centeredText(
                minecraft.font,
                text,
                x, y,
                0xAA000000 | config.color
        );
    }

    private static boolean shouldRender(Minecraft minecraft) {
        if (!config.enableMod) return false;
        if (minecraft.player == null) return false;
        if (config.alwaysShow) return true;
        return minecraft.player.gameMode() == GameType.SURVIVAL || minecraft.player.gameMode() == GameType.ADVENTURE;
    }
}