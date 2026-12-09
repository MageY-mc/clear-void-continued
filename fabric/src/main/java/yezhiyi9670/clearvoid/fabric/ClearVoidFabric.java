package yezhiyi9670.clearvoid.fabric;

import net.fabricmc.api.ClientModInitializer;
import yezhiyi9670.clearvoid.ClearVoid;

public final class ClearVoidFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClearVoid.init();
    }
}
