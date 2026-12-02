package xox.labvorty.guided;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import xox.labvorty.guided.compat.vortylib.VortyLibCompat;

public final class GuidedMod {
    public static final String MOD_ID = "guided";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static GuidedPlatform platform = new GuidedPlatform() {
        @Override
        public boolean isModLoaded(String modId) {
            return false;
        }
    };

    public static void init(GuidedPlatform p) {
        platform = p;
        if (platform.isModLoaded("vortylib")) {
            VortyLibCompat.register();
        }
    }
}
