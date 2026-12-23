package com.omniopt.mixin;

import com.omniopt.config.OmniOptConfig;
import com.omniopt.opt.CullingEngine;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.RenderGlobal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderGlobal.class)
public class MixinRenderGlobal {
    @Inject(method = "renderEntities", at = @At("HEAD"))
    private void omniopt$beginFrame(CallbackInfo ci) {
        CullingEngine.beginFrame();
    }

    @Inject(method = "spawnEntityFX(IZDDDDDD[I)Lnet/minecraft/client/particle/EntityFX;", at = @At("HEAD"), cancellable = true)
    private void omniopt$budgetParticles(int particleID, boolean ignoreRange, double x, double y, double z,
                                         double xSpeed, double ySpeed, double zSpeed, int[] parameters,
                                         CallbackInfoReturnable<EntityFX> cir) {
        if (particleID == 41 && OmniOptConfig.disableWeatherParticles) {
            cir.setReturnValue(null);
            return;
        }
        if (!CullingEngine.allowParticle(OmniOptConfig.maxParticlesPerFrame)) {
            cir.setReturnValue(null);
        }
    }
}