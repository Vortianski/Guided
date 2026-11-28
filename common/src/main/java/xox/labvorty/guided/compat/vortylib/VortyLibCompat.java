package xox.labvorty.guided.compat.vortylib;

import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.guided.data.page.FormattingRegistry;
import xox.labvorty.vortylib.data.text.StyleEffects;
import xox.labvorty.vortylib.data.text.TextEffect;
import xox.labvorty.vortylib.data.text.TextEffects;

import java.util.List;

public final class VortyLibCompat {
    public static void register() {
        registerEffect("rainbow", "rainbow");
        registerEffect("wave", "wave");
        registerEffect("shake", "shake");
    }

    private static void registerEffect(
            String marker,
            String specification
    ) {
        FormattingRegistry.register(
                ResourceLocation.fromNamespaceAndPath(
                        "vortylib", marker
                ),
                marker,
                style -> applyEffect(style, specification)
        );
    }

    private static Style applyEffect(
            Style style,
            String specification
    ) {
        TextEffect effect = TextEffects.parse(specification);

        if (effect == null) {
            return style;
        }

        List<TextEffect> effects = TextEffects.merge(
                StyleEffects.get(style),
                List.of(effect)
        );

        return StyleEffects.withEffects(style, effects);
    }
}