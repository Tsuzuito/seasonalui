package net.tsuzuito.seasonalui.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.tsuzuito.seasonalui.client.SnowParticles;
import net.tsuzuito.seasonalui.client.config.SeasonalUIConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {

    @Unique
    private final Minecraft minecraft = Minecraft.getInstance();

    @Unique
    private SeasonalUIConfig config = SeasonalUIConfig.getInstance();

    @Unique
    private static final Random RANDOM = new Random();

    @Unique
    private static final Identifier[] SNOW_TEXTURES = {
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/1.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/2.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/3.png"),
            Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/particles/4.png")
    };

    @Unique
    private List<SnowParticles> snowParticles = new ArrayList<>();

    @Inject(method = "init", at = @At("TAIL"))
    private void initSnow(CallbackInfo ci) {
        snowParticles.clear();
        for(int i = 0; i < config.snowAmount; i++){
            Identifier texture = SNOW_TEXTURES[RANDOM.nextInt(SNOW_TEXTURES.length)];
            //graphics.blit(Minecraft Instance, random, renderPipeline, textureIdentifier, x, y, textureStartX, textureStartY, renderWidth, renderHeight, textureWidth, textureHeight, smoothSnow, rotation)
            snowParticles.add(new SnowParticles(minecraft, RANDOM, RenderPipelines.GUI_TEXTURED, texture, 0, -50, 0, 0, 9, 9, 3, 3, config.smoothSnowMovement, config.rotateSnow));
        }
    }

    @Inject(method = "extractRenderState", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screens/TitleScreen;extractPanorama(Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V",
            shift = At.Shift.AFTER))
    private void renderMyTexture(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci){
        for (SnowParticles particle : snowParticles) {
            particle.render(graphics);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void addTickCount(CallbackInfo ci){
        for (SnowParticles particle : snowParticles) {
            particle.tick();
        }
    }
}
