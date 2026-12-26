package net.tsuzuito.seasonalui.client.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.tsuzuito.seasonalui.client.config.SeasonalUIConfig;
import net.tsuzuito.seasonalui.client.renderer.SnowButtonRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractButton.class)
public abstract class AbstractButtonMixin {

    @Inject(method = "extractWidgetRenderState", at = @At("TAIL"))
    private void seasonalui$renderSnow(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci){
        SeasonalUIConfig config = SeasonalUIConfig.getInstance();

        if(!config.buttonDecorations){ return; }

        AbstractButton button = (AbstractButton) (Object) this;
        SnowButtonRenderer.render(button, graphics);
    }
}
