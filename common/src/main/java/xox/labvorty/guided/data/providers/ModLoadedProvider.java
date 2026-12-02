package xox.labvorty.guided.data.providers;

import com.google.gson.JsonObject;
import net.minecraft.client.player.LocalPlayer;
import xox.labvorty.guided.GuidedMod;

public class ModLoadedProvider implements ConditionProvider {
    @Override
    public boolean test(JsonObject jsonObject, LocalPlayer localPlayer) {
        if (jsonObject.has("mod")) {
            return GuidedMod.platform.isModLoaded(jsonObject.get("mod").getAsString());
        }

        return false;
    }
}
