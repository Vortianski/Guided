package xox.labvorty.guided.data.page;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public final class RegistryShapelessCraftingPage extends BuiltinPage {
    public RegistryShapelessCraftingPage(JsonObject definition) {
        super("guided:registry_shapeless_crafting", definition, PageTypes.get(ResourceLocation.parse("guided:registry_shapeless_crafting")));
    }
}