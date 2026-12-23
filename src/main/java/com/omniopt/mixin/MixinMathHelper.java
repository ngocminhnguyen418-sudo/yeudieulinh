package com.omniopt.mixin;

import com.omniopt.config.OmniOptConfig;
import com.omniopt.math.FastMathTable;
import net.minecraft.util.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MathHelper.class)
public class MixinMathHelper {
    @Inject(method = "sin", at = @At("HEAD"), cancellable = true)
    private static void omniopt$sin(float value, CallbackInfoReturnable<Float> cir) {
        if (OmniOptConfig.fastMath) {
            cir.setReturnValue(FastMathTable.sin(value));
        }
    }

    @Inject(method = "cos", at = @At("HEAD"), cancellable = true)
    private static void omniopt$cos(float value, CallbackInfoReturnable<Float> cir) {
        if (OmniOptConfig.fastMath) {
            cir.setReturnValue(FastMathTable.cos(value));
        }
    }
}