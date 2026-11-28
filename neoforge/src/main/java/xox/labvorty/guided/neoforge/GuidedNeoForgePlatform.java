package xox.labvorty.guided.neoforge;

import net.neoforged.fml.ModList;
import xox.labvorty.guided.GuidedPlatform;

public class GuidedNeoForgePlatform implements GuidedPlatform {
    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }
}
