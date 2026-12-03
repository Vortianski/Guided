package xox.labvorty.guided.data.page;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public final class RegistrySmokingPage extends BuiltinPage {
    public RegistrySmokingPage(JsonObject definition) {
        super("guided:registry_smoking", definition, PageTypes.get(ResourceLocation.parse("guided:registry_smoking")));
    }
}