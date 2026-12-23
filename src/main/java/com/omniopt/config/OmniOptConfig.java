package com.omniopt.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class OmniOptConfig {
    public static Configuration config;

    public static boolean entityCulling = true;
    public static boolean disableEntityShadows = false;
    public static boolean disableFog = false;
    public static boolean disableWeatherParticles = false;
    public static boolean disableEnchantGlint = false;
    public static int maxParticlesPerFrame = 400;

    public static boolean fastMath = true;
    public static boolean optimizeLighting = true;
    public static boolean deduplicateModels = true;

    public static boolean fpsReducer = true;
    public static int unfocusedFpsCap = 15;
    public static long afkTimeoutMs = 120_000L;

    public static void init(File configFile) {
        config = new Configuration(configFile);
        sync();
    }

    public static void sync() {
        entityCulling = config.getBoolean("entityCulling", "rendering", true, "Skip rendering occluded entities/tile entities");
        disableEntityShadows = config.getBoolean("disableEntityShadows", "rendering", false, "Disable entity shadow blobs");
        disableFog = config.getBoolean("disableFog", "rendering", false, "Disable world fog");
        disableWeatherParticles = config.getBoolean("disableWeatherParticles", "rendering", false, "Disable rain/snow particles");
        disableEnchantGlint = config.getBoolean("disableEnchantGlint", "rendering", false, "Disable enchantment glint overlay");
        maxParticlesPerFrame = config.getInt("maxParticlesPerFrame", "rendering", 400, 32, 4096, "Dynamic particle budget");

        fastMath = config.getBoolean("fastMath", "engine", true, "Lookup-table sin/cos and GC-light helpers");
        optimizeLighting = config.getBoolean("optimizeLighting", "engine", true, "Throttle redundant light checks");
        deduplicateModels = config.getBoolean("deduplicateModels", "memory", true, "Deduplicate baked model references");

        fpsReducer = config.getBoolean("fpsReducer", "window", true, "Cap FPS when unfocused or AFK");
        unfocusedFpsCap = config.getInt("unfocusedFpsCap", "window", 15, 5, 60, "Target FPS when unfocused/AFK");
        afkTimeoutMs = config.getInt("afkTimeoutSeconds", "window", 120, 15, 1800, "AFK timeout in seconds") * 1000L;

        if (config.hasChanged()) {
            config.save();
        }
    }

    public static void applyLowEndIntelPreset() {
        Minecraft mc = Minecraft.getMinecraft();
        GameSettings gs = mc.gameSettings;

        gs.useVbo = true;
        gs.enableVsync = false;
        gs.fancyGraphics = false;
        gs.ambientOcclusion = 0;
        gs.mipmapLevels = 2;
        gs.particleSetting = 2;
        gs.saveOptions();

        entityCulling = true;
        disableEntityShadows = true;
        disableWeatherParticles = true;
        maxParticlesPerFrame = 160;
        fastMath = true;
        optimizeLighting = true;
        deduplicateModels = true;
        fpsReducer = true;
        unfocusedFpsCap = 15;

        config.get("rendering", "entityCulling", true).set(true);
        config.get("rendering", "disableEntityShadows", false).set(true);
        config.get("rendering", "disableWeatherParticles", false).set(true);
        config.get("rendering", "maxParticlesPerFrame", 400).set(160);
        config.get("window", "fpsReducer", true).set(true);
        config.get("window", "unfocusedFpsCap", 15).set(15);
        config.save();
    }
}