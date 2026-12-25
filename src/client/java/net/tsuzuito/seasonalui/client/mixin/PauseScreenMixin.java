package net.tsuzuito.seasonalui.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.PauseScreen;
import net.tsuzuito.seasonalui.client.SnowParticleManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PauseScreen.class)
public abstract class PauseScreenMixin {

    @Shadow
    @Final
    private boolean showPauseMenu;

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void seasonalui$renderSnow(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        if(this.showPauseMenu){
            SnowParticleManager.render(Minecraft.getInstance(), graphics);
        }
    }
}