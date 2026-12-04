package io.github.bizcub.dropRepair.config;

import io.github.bizcub.dropRepair.DropRepair;
import io.github.bizcub.simpleConfigLib.autoconfig.ConfigHolder;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.AutoConfig;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.DecimalSlider;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.ItemSelector;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.ListConfig;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.Slider;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.Tooltip;

import java.util.ArrayList;
import java.util.List;

@AutoConfig(name = DropRepair.MOD_ID, snakeCaseKeys = true, translate = true)
public class SimpleConfig {

    public static ConfigHolder<SimpleConfig> getInstance() {
        return ConfigHolder.register(SimpleConfig.class);
    }

    @Tooltip
    @DecimalSlider(min = 0.005, max = 1.0, step = 0.005, percent = true)
    public float repairFraction = 0.125F;

    @Tooltip
    public double radius = 1.5;

    @Tooltip
    @Slider(min = 1, max = 100)
    public int checkInterval = 10;

    @Tooltip
    @ListConfig(translateElements = true)
    public List<RepairEntry> repairMaterials = new ArrayList<>();

    public static class RepairEntry {

        @Tooltip
        @ItemSelector
        public String item = "";

        @Tooltip
        @ListConfig(expanded = true)
        @ItemSelector
        public List<String> materials = new ArrayList<>(List.of(""));
    }
}
