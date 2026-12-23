package com.omniopt.mixin;

import com.omniopt.config.OmniOptConfig;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MixinMinecraftFps {
    private static long omniopt$lastInputTime = System.currentTimeMillis();

    @Inject(method = "getLimitFramerate", at = @At("HEAD"), cancellable = true)
    private void omniopt$throttleFps(CallbackInfoReturnable<Integer> cir) {
        if (!OmniOptConfig.fpsReducer) {
            return;
        }
        Minecraft mc = (Minecraft) (Object) this;
        long now = System.currentTimeMillis();
        if (Display.isActive() && mc.currentScreen == null) {
            omniopt$lastInputTime = now;
        }
        boolean unfocused = !Display.isActive();
        boolean afk = (now - omniopt$lastInputTime) >= OmniOptConfig.afkTimeoutMs;
        if (unfocused || afk) {
            cir.setReturnValue(OmniOptConfig.unfocusedFpsCap);
        }
    }
}