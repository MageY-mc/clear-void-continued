package yezhiyi9670.clearvoid.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import yezhiyi9670.clearvoid.ClearVoid;

@Mod(value = ClearVoid.MOD_ID, dist = Dist.CLIENT)
public final class ClearVoidNeoForge {
    public ClearVoidNeoForge() {
        ClearVoid.init();
    }
}
