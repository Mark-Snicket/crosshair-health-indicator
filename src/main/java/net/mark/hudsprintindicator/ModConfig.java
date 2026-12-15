package net.mark.hudsprintindicator;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = HUDSprintIndicatorClient.MOD_ID)
public class ModConfig implements ConfigData {

    public boolean enableMod = true;
    public boolean alwaysShow = true;

    @ConfigEntry.Gui.Excluded
    public static final int TEXT_COLOR_DEFAULT = 0xFFFFFF;
    @ConfigEntry.ColorPicker
    public int color = TEXT_COLOR_DEFAULT;

    public String textWhenSprinting = "|";
    public String textWhenNotSprinting = "_";

    @ConfigEntry.Gui.CollapsibleObject(startExpanded = true)
    PositionModification positionModification = new PositionModification();
    public static class PositionModification implements ConfigData {
        public int offsetX = 0;
        public int offsetY = 0;
    }
}