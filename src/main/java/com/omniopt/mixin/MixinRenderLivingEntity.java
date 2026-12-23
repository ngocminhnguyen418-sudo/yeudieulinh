package com.omniopt.mixin;

import com.omniopt.config.OmniOptConfig;
import com.omniopt.opt.CullingEngine;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RendererLivingEntity.class)
public class MixinRenderLivingEntity {
    @Inject(method = "doRender", at = @At("HEAD"), cancellable = true)
    private void omniopt$cullHidden(EntityLivingBase entity, double x, double y, double z,
                                    float entityYaw, float partialTicks, CallbackInfo ci) {
        if (OmniOptConfig.entityCulling && CullingEngine.isEntityOccluded(entity)) {
            ci.cancel();
        }
    }
}