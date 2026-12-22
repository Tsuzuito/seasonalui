package net.tsuzuito.seasonalui.client;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import java.util.Random;

public class SnowParticles {

    private final Minecraft minecraft;
    private final Random random;
    private final RenderPipeline renderPipeline;
    private final Identifier textureIdentifier;
    private int x;
    private int y;
    private final int textureStartX;
    private final int textureStartY;
    private final float renderWidth;
    private final float renderHeight;
    private final float textureWidth;
    private final float textureHeight;
    private final boolean smoothMovement;
    private final boolean allowRotate;

    private boolean movingRight = true;

    private final double startX;
    private final double startY;
    private final double phase;
    private final long startTime;
    private final double startRotation;
    private final double rotationSpeed;

    private static final double SPEED_Y = 35.0;
    private static final double DRIFT_AMPLITUDE = 15.0;
    private static final double DRIFT_FREQUENCY = 0.7;

    public SnowParticles(Minecraft minecraft , Random random ,RenderPipeline renderPipeline, Identifier textureIdentifier, int x, int y, int textureStartX, int textureStartY, float renderWidth, float renderHeight, float textureWidth, float textureHeight, boolean smoothMovement, boolean allowRotate){
        this.minecraft = minecraft;
        this.random = random;
        this.renderPipeline = renderPipeline;
        this.textureIdentifier = textureIdentifier;
        this.textureStartX = textureStartX;
        this.textureStartY = textureStartY;
        this.renderWidth = renderWidth;
        this.renderHeight = renderHeight;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.smoothMovement = smoothMovement;
        this.allowRotate = allowRotate;

        int windowWidth = Math.max(1, minecraft.getWindow().getGuiScaledWidth());
        int windowHeight = Math.max(1, minecraft.getWindow().getGuiScaledHeight());

        this.x = random.nextInt(windowWidth);
        this.y = random.nextInt(windowHeight);

        this.startX = random.nextDouble() * Math.max(1, windowWidth - (int) renderWidth);
        this.startY = random.nextDouble() * windowHeight;

        this.startTime = System.nanoTime();

        //i hate math
        this.phase = random.nextDouble() * Math.PI * 2;

        this.startRotation = random.nextDouble() * Math.PI * 2;

        double speed = 0.3 + random.nextDouble() * 1.2;

        if (random.nextBoolean()) {
            this.rotationSpeed = speed;
        } else {
            this.rotationSpeed = -speed;
        }
    }

    public void tick(){
        if(smoothMovement){ return; }

        int windowWidth = minecraft.getWindow().getGuiScaledWidth();
        int windowHeight = minecraft.getWindow().getGuiScaledHeight();
        int spriteWidth = (int) renderWidth;

        if (random.nextInt(20) == 0) {
            movingRight = !movingRight;
        }

        if(movingRight){
            x += 1;
        } else {
            x -= 1;
        }

        if(x < 0){
            x = 0;
            movingRight = true;

        } else if (x > windowWidth - spriteWidth) {
            x = Math.max(0, windowWidth - spriteWidth);
            movingRight = false;

        }

        y += 1;

        if(y >= windowHeight){
            y = -(int) renderHeight;
            x = random.nextInt(Math.max(1, windowWidth - spriteWidth + 1));
        }
    }

    public void render(GuiGraphicsExtractor graphics) {
        double renderX;
        double renderY;

        double elapsed = (System.nanoTime() - startTime) / 1_000_000_000.0;

        if (smoothMovement) {
            //swing
            int windowWidth = minecraft.getWindow().getGuiScaledWidth();
            int windowHeight = minecraft.getWindow().getGuiScaledHeight();

            double range = windowHeight + renderHeight;

            renderY = (startY + SPEED_Y * elapsed + renderHeight) % range - renderHeight;

            renderX = startX + DRIFT_AMPLITUDE * Math.sin(elapsed * DRIFT_FREQUENCY + phase);

            renderX = Math.max(0, Math.min(windowWidth - renderWidth, renderX));

        } else {
            renderX = x;
            renderY = y;
        }

        if (allowRotate) {
            //Geometry Dash 2.1 rotate trigger
            float rotation = (float) (startRotation + rotationSpeed * elapsed);

            //save current transformation state
            graphics.pose().pushMatrix();

            //set Center of texture
            graphics.pose().translate((float) (renderX + renderWidth / 2.0), (float) (renderY + renderHeight / 2.0));

            //rotate
            graphics.pose().rotate(rotation);

            //render
            graphics.blit(
                    renderPipeline,
                    textureIdentifier,
                    -(int) (renderWidth / 2),
                    -(int) (renderHeight / 2),
                    textureStartX,
                    textureStartY,
                    (int) renderWidth,
                    (int) renderHeight,
                    (int) textureWidth,
                    (int) textureHeight,
                    (int) textureWidth,
                    (int) textureHeight
            );

            //restore previous transformation state
            graphics.pose().popMatrix();

        } else {
            // draw without rotation
            graphics.pose().pushMatrix();

            graphics.pose().translate((float) renderX, (float) renderY);

            graphics.blit(
                    renderPipeline,
                    textureIdentifier,
                    0,
                    0,
                    textureStartX,
                    textureStartY,
                    (int) renderWidth,
                    (int) renderHeight,
                    (int) textureWidth,
                    (int) textureHeight,
                    (int) textureWidth,
                    (int) textureHeight
            );
            graphics.pose().popMatrix();
        }
    }
}