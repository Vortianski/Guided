package xox.labvorty.guided.data.page;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public final class RegistrySmeltingPage extends BuiltinPage {
    public RegistrySmeltingPage(JsonObject definition) {
        super("guided:registry_smelting", definition, PageTypes.get(ResourceLocation.parse("guided:registry_smelting")));
    }
}