package net.tsuzuito.seasonalui.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.tsuzuito.seasonalui.client.config.SeasonalUIConfig;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class SnowParticleManager {

    private static final Random RANDOM = new Random();

    private static final Identifier[] SNOW_TEXTURES = {
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/1.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/2.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/3.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/4.png")
    };

    private static final List<SnowParticles> PARTICLES = new ArrayList<>();

    private static int lastWidth = -1;
    private static int lastHeight = -1;

    private static int lastSnowAmount = -1;
    private static boolean lastSmoothMovement;
    private static boolean lastRotateSnow;

    private SnowParticleManager(){}

    private static void clear(){
        PARTICLES.clear();

        lastWidth = -1;
        lastHeight = -1;
        lastSnowAmount = -1;
    }

    private static void initialize(Minecraft minecraft){
        Screen screen = minecraft.gui.screen();

        if(screen == null){
            clear();
            return;
        }

        int width = minecraft.getWindow().getGuiScaledWidth();
        int height = minecraft.getWindow().getGuiScaledHeight();
        SeasonalUIConfig config = SeasonalUIConfig.getInstance();

        //reset snow only list is empty, settings or window size has changed
        if(!PARTICLES.isEmpty()
                && width == lastWidth
                && height == lastHeight
                && config.snowAmount == lastSnowAmount
                && config.smoothSnowMovement == lastSmoothMovement
                && config.rotateSnow == lastRotateSnow){
            return;
        }

        PARTICLES.clear();

        lastWidth = width;
        lastHeight = height;
        lastSnowAmount = config.snowAmount;
        lastSmoothMovement = config.smoothSnowMovement;
        lastRotateSnow = config.rotateSnow;

        for(int i = 0; i < config.snowAmount; i++){
            Identifier texture = SNOW_TEXTURES[RANDOM.nextInt(SNOW_TEXTURES.length)];

            PARTICLES.add(new SnowParticles(
                    minecraft,
                    RANDOM,
                    RenderPipelines.GUI_TEXTURED,
                    texture,
                    0, -50, 0, 0, 9, 9, 3, 3,
                    config.smoothSnowMovement,
                    config.rotateSnow));
        }
    }

    public static void tick(Minecraft minecraft){
        if(minecraft.gui.screen() == null){
            clear();
            return;
        }

        initialize(minecraft);

        for(SnowParticles particle : PARTICLES){
            particle.tick();
        }
    }

    public static void render(Minecraft minecraft, GuiGraphicsExtractor graphics){
        if(minecraft.gui.screen() == null){ return; }

        initialize(minecraft);

        for(SnowParticles particle : PARTICLES){
            particle.render(graphics);
        }
    }
}