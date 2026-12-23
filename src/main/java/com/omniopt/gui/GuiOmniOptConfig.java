package com.omniopt.gui;

import com.omniopt.config.OmniOptConfig;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiOmniOptConfig extends GuiConfig {
    private static final int PRESET_BUTTON_ID = 9901;

    public GuiOmniOptConfig(GuiScreen parent) {
        super(parent, OmniOptConfig.config.getCategoryNames().stream()
            .map(name -> new net.minecraftforge.common.config.ConfigElement(OmniOptConfig.config.getCategory(name)))
            .collect(java.util.stream.Collectors.toList()),
            "omniopt", false, false, "OmniOpt 1.8.9 Settings");
    }

    @Override
    public void initGui() {
        super.initGui();
        this.buttonList.add(new GuiButton(PRESET_BUTTON_ID, this.width / 2 - 100, this.height - 29, 200, 20,
            "Low-End Intel Graphics Preset"));
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == PRESET_BUTTON_ID) {
            OmniOptConfig.applyLowEndIntelPreset();
            this.mc.displayGuiScreen(this.parentScreen);
            return;
        }
        try {
            super.actionPerformed(button);
        } catch (Exception ignored) {
        }
        OmniOptConfig.sync();
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        OmniOptConfig.sync();
    }
}