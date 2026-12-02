package xox.labvorty.guided.data.providers;

import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public class GameModeProvider implements ConditionProvider {
    @Override
    public boolean test(JsonObject jsonObject, LocalPlayer localPlayer) {
        if (jsonObject.has("game_mode") && Minecraft.getInstance().gameMode != null) {
            String current = switch (Minecraft.getInstance().gameMode.getPlayerMode()) {
                case CREATIVE -> "creative";
                case SURVIVAL -> "survival";
                case ADVENTURE -> "adventure";
                case SPECTATOR -> "spectator";
            };
            return current.equals(jsonObject.get("game_mode").getAsString());
        }

        return false;
    }
}
