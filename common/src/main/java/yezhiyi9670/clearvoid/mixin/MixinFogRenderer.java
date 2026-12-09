package yezhiyi9670.clearvoid.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FogRenderer.class)
public final class MixinFogRenderer {
    // MC 26.3 & 26.4: shifts void fog darkness onset down to void-damage height (minY - 64)
    @WrapOperation(
            method = "computeFogColor",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/ClientLevel;getMinY()I"
            )
    )
    private int clearVoid$lowerVoidFogMinY(ClientLevel instance, Operation<Integer> original) {
        return original.call(instance) - 64;
    }
}
