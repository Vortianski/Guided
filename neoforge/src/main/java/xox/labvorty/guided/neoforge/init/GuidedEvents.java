package xox.labvorty.guided.neoforge.init;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import xox.labvorty.guided.data.registry.BookCreativeTabs;

@EventBusSubscriber
public class GuidedEvents {
    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        BookCreativeTabs.populate(
                event.getTabKey().location(),
                event::accept
        );
    }
}
