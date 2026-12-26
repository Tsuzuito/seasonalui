package net.tsuzuito.seasonalui.client.renderer;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;

public final class SnowButtonRenderer {

    private SnowButtonRenderer() {}

    private static final Identifier[] LEFT = {
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/buttons/snow_left_8x20_01.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/buttons/snow_left_8x20_02.png")
    };

    private static final Identifier[] MIDDLE = {
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/buttons/snow_middle_32x20_01.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/buttons/snow_middle_32x20_02.png")
    };

    private static final Identifier[] RIGHT = {
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/buttons/snow_right_8x20_01.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/buttons/snow_right_8x20_02.png")
    };

    private record ButtonVariants(int left, int middle, int right) {}

    private static final Random RANDOM = new Random();
    private static final Map<AbstractButton, ButtonVariants> BUTTON_VARIANTS = new WeakHashMap<>();

    private static final int TEXTURE_HEIGHT = 20;
    private static final int LEFT_WIDTH = 8;
    private static final int MIDDLE_WIDTH = 32;
    private static final int RIGHT_WIDTH = 8;

    private static final int HORIZONTAL_OVERHANG = 2;
    private static final int OVERLAP = 2;

    private static ButtonVariants getVariants() {
        return new ButtonVariants(
                RANDOM.nextInt(LEFT.length),
                RANDOM.nextInt(MIDDLE.length),
                RANDOM.nextInt(RIGHT.length)
        );
    }

    public static void render(AbstractButton button, GuiGraphicsExtractor graphics) {
        int x = button.getX();
        int y = button.getY() - 4;
        int width = button.getWidth();

        if (width <= 12){ return; }

        ButtonVariants variants = BUTTON_VARIANTS.get(button);

        if (variants == null) {
            variants = getVariants();
            BUTTON_VARIANTS.put(button, variants);
        }

        //fade
        float alpha = button.getAlpha();
        int color = ARGB.white(alpha);

        Identifier leftTexture = LEFT[variants.left()];
        Identifier middleTexture = MIDDLE[variants.middle()];
        Identifier rightTexture = RIGHT[variants.right()];

        int middleX = x + LEFT_WIDTH - OVERLAP;
        int middleEnd = x + width - RIGHT_WIDTH + OVERLAP;
        int middleWidth = middleEnd - middleX;

        int offset = 0;

        while (offset < middleWidth){
            int segmentWidth = Math.min(MIDDLE_WIDTH, middleWidth - offset);

            //center
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    middleTexture,
                    middleX + offset,
                    y,
                    0.0F,
                    0.0F,
                    segmentWidth,
                    TEXTURE_HEIGHT,
                    MIDDLE_WIDTH,
                    TEXTURE_HEIGHT,
                    color
            );

            offset += segmentWidth;
        }

        //left
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                leftTexture,
                x - HORIZONTAL_OVERHANG,
                y,
                0.0F,
                0.0F,
                LEFT_WIDTH,
                TEXTURE_HEIGHT,
                LEFT_WIDTH,
                TEXTURE_HEIGHT,
                color
        );

        //right
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                rightTexture,
                x + width - RIGHT_WIDTH + HORIZONTAL_OVERHANG,
                y,
                0.0F,
                0.0F,
                RIGHT_WIDTH,
                TEXTURE_HEIGHT,
                RIGHT_WIDTH,
                TEXTURE_HEIGHT,
                color
        );
    }
}