package xox.labvorty.guided.fabric;

import net.fabricmc.loader.api.FabricLoader;
import xox.labvorty.guided.GuidedPlatform;

public class GuidedFabricPlatform implements GuidedPlatform {
    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
