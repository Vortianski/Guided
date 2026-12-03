package xox.labvorty.guided.data.page;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public final class RegistryShapedCraftingPage extends BuiltinPage {
    public RegistryShapedCraftingPage(JsonObject definition) {
        super("guided:registry_shaped_crafting", definition, PageTypes.get(ResourceLocation.parse("guided:registry_shaped_crafting")));
    }
}