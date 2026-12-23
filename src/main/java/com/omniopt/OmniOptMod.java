package com.omniopt;

import com.omniopt.config.OmniOptConfig;
import com.omniopt.gui.GuiOmniOptConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.IModGuiFactory;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

import java.util.Set;

@Mod(
    modid = OmniOptMod.MODID,
    name = "OmniOpt",
    version = "1.0.0",
    clientSideOnly = true,
    guiFactory = "com.omniopt.OmniOptMod$ConfigFactory"
)
public class OmniOptMod {
    public static final String MODID = "omniopt";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        OmniOptConfig.init(event.getSuggestedConfigurationFile());
    }

    public static class ConfigFactory implements IModGuiFactory {
        @Override public void initialize(Minecraft minecraftInstance) {}
        @Override public Class<? extends GuiScreen> mainConfigGuiClass() { return GuiOmniOptConfig.class; }
        @Override public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() { return null; }
        @Override public RuntimeOptionGuiHandler getHandlerFor(RuntimeOptionCategoryElement elementSetting) { return null; }
    }
}