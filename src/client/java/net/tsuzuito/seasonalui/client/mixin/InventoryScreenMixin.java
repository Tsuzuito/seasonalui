package net.tsuzuito.seasonalui.client.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.tsuzuito.seasonalui.client.mixin.accessor.AbstractContainerScreenAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {

    @Unique
    private static final Identifier INVENTORY_HEADER = Identifier.fromNamespaceAndPath("seasonalui", "textures/gui/inventory_header.png");

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void seasonalui$renderInventoryHeader(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci){
        AbstractContainerScreenAccessor accessor = (AbstractContainerScreenAccessor) (Object) this;

        int left = accessor.seasonalui$getLeftPos();
        int top = accessor.seasonalui$getTopPos();
        int width = accessor.seasonalui$getImageWidth();

        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                INVENTORY_HEADER,
                left,
                top - 20,
                0.0F,
                0.0F,
                width,
                20,
                176,
                20
        );
    }
}
