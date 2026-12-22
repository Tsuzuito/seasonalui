package net.tsuzuito.seasonalui.client.mixin;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Button.Plain.class)
public abstract class ButtonMixin {

    private static final Identifier OVERLAY =
            Identifier.fromNamespaceAndPath(
                    "seasonalui", "textures/gui/button_overlay.png"
            );

    @Inject(
            method = "extractContents",
            at = @At("TAIL")
    )
    private void seasonalui$renderOverlay(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float partialTick,
            CallbackInfo ci
    ) {
        Button button = (Button) (Object) this;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                OVERLAY,
                button.getX(),
                button.getY(),
                0.0F,
                0.0F,
                button.getWidth(),
                button.getHeight(),
                button.getWidth(),
                button.getHeight()
        );
    }
}