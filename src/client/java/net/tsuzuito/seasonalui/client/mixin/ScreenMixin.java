package net.tsuzuito.seasonalui.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.tsuzuito.seasonalui.client.SnowParticleManager;

@Mixin(Screen.class)
public abstract class ScreenMixin {

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void seasonalui$renderSnow(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci){
        if((Object) this instanceof TitleScreen){
            return;
        }

        SnowParticleManager.render(Minecraft.getInstance(), graphics);
    }
}