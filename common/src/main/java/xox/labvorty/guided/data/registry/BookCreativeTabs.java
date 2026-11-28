package xox.labvorty.guided.data.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.guided.data.book.BookDefinition;
import xox.labvorty.guided.data.registry.BookRegistry;
import xox.labvorty.guided.init.GuidedDataComponents;
import xox.labvorty.guided.init.GuidedItems;

import java.util.Map;
import java.util.function.Consumer;

public final class BookCreativeTabs {
    public static void populate(
            ResourceLocation tabId,
            Consumer<ItemStack> output
    ) {
        if (tabId == null) {
            return;
        }

        for (Map.Entry<ResourceLocation, BookDefinition> entry :
                BookRegistry.getRegistry().entrySet()) {

            BookDefinition definition = entry.getValue();

            if (!tabId.equals(definition.creativeTab())) {
                continue;
            }

            ItemStack itemStack = new ItemStack(GuidedItems.GUIDE_BOOK.get());
            itemStack.set(GuidedDataComponents.BOOK_ID.get(), entry.getKey());

            output.accept(itemStack);
        }
    }
}