package com.omniopt.mixin;

import com.omniopt.config.OmniOptConfig;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public class MixinWorldLight {
    @Inject(method = "checkLightFor", at = @At("HEAD"), cancellable = true)
    private void omniopt$checkLightFor(EnumSkyBlock lightType, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (!OmniOptConfig.optimizeLighting) {
            return;
        }
        World world = (World) (Object) this;
        if (!world.isAreaLoaded(pos, 16)) {
            cir.setReturnValue(false);
        }
    }
}