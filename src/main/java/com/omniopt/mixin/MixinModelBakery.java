package com.omniopt.mixin;

import com.omniopt.config.OmniOptConfig;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.util.IRegistry;
import net.minecraft.util.RegistrySimple;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.IdentityHashMap;

@Mixin(ModelBakery.class)
public class MixinModelBakery {
    private static final IdentityHashMap<Integer, IBakedModel> OMNIOPT_MODEL_POOL = new IdentityHashMap<>();

    @Inject(method = "setupModelRegistry", at = @At("RETURN"))
    private void omniopt$dedup(CallbackInfoReturnable<IRegistry> cir) {
        if (!OmniOptConfig.deduplicateModels) {
            return;
        }
        IRegistry registry = cir.getReturnValue();
        if (!(registry instanceof RegistrySimple)) {
            return;
        }
        RegistrySimple simple = (RegistrySimple) registry;
        for (Object key : simple.getKeys()) {
            Object val = simple.getObject(key);
            if (val instanceof IBakedModel) {
                IBakedModel model = (IBakedModel) val;
                int hash = System.identityHashCode(model);
                OMNIOPT_MODEL_POOL.putIfAbsent(hash, model);
            }
        }
    }
}
