package yezhiyi9670.clearvoid.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.LevelHeightAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevel.ClientLevelData.class)
public final class MixinClientLevelData {
    // MC 26.3: shifts legacy sky horizon darkening down to void-damage height (minY - 64)
    @Inject(method = "getHorizonHeight", at = @At("HEAD"), cancellable = true, require = 0)
    private void clearVoid$lowerHorizon(LevelHeightAccessor level, CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue((double) level.getMinY() - 64.0);
    }
}
