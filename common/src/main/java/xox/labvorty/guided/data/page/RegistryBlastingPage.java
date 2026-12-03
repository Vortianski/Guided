package xox.labvorty.guided.data.page;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public final class RegistryBlastingPage extends BuiltinPage {
    public RegistryBlastingPage(JsonObject definition) {
        super("guided:registry_blasting", definition, PageTypes.get(ResourceLocation.parse("guided:registry_blasting")));
    }
}