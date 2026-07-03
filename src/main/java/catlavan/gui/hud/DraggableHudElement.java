package catlavan.gui.hud;

import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.module.render.HudElementsModule;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.util.AnimationUtil;
import catlavan.util.IntPair;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import catlavan.util.UiScaleUtil;
import java.awt.Color;
import sg.пЪ;

public class DraggableHudElement implements McContextHolder {
   float width;
   float x;
   Module module;
   float snapOffsetX = 0.0F;
   float snapOffsetY = 0.0F;
   float hoverAlpha = 0.0F;
   String category;
   float dragStartX;
   float dragStartY;
   float savedX;
   float savedY;
   boolean dragging;
   float relativeGrabX;
   float relativeGrabY;
   float lastMouseX;
   float lastMouseY;
   static String snapTagName = "new";
   float snapThresholdAbove;
   float snapThresholdHorizontal;
   float snapOffsetRight;
   float snapOffsetRightX;
   float snapLeftThreshold;
   float snapLeftOffset;
   float snapVerticalThreshold;
   float snapVerticalOffsetX;
   float snapVerticalOffsetY;
   boolean snapHorizontalActive;
   boolean snapVerticalActive;
   Timer snapHorizontalTimer;
   Timer field_Lsg;
   float y;
   float height;
   long snapHorizontalDelay;
   long snapVerticalDelay;
   float hoverAlphaTarget;
   static float hoverAlphaLerpSpeed = 9.0F;
   static String hoverTooltipText = "Зажмите чтобы перетащить.";
   static float hoverTooltipOffsetY = 5.0F;

   public void setWidth(float var1) {
      this.width = var1;
   }

   public void setX(float var1) {
      this.x = var1;
   }

   public Module getModule() {
      return this.module;
   }

   public DraggableHudElement(Module var1, String var2, float var3, float var4) {
      this.module = var1;
      this.category = var2;
      this.x = var3;
      this.dragStartX = var4;
      this.dragStartY = var3;
      this.savedX = var4;
   }

   private float getX() {
      return (float)McContextHolder.mc.getMainWindow().getFramebufferWidth() / this.getWidth();
   }

   public void setHeight(float var1) {
      this.dragStartX = var1;
   }

   public float getHeight() {
      return this.savedY;
   }

   public float getSavedHeight() {
      return this.dragStartX;
   }

   public void setY(float var1) {
      this.savedY = var1;
   }

   private float getSavedY() {
      return (float)McContextHolder.mc.getMainWindow().getFramebufferHeight() / this.getWidth();
   }

   private double getGuiScale() {
      return (double)McContextHolder.mc.getMainWindow().calcGuiScale(McContextHolder.mc.gameSettings.guiScale, McContextHolder.mc.getForceUnicodeFont());
   }

   public final void onMousePressed(double var1, double var3, int var5) {
      IntPair var6 = this.transformMouseCoords((int)var1, (int)var3, this.getWidth());
      var1 = (double)var6.getFirst();
      var3 = (double)var6.getSecond();
      if (var5 == 0 && RenderUtil.isPointInRect(var1, var3, (double)this.x, (double)this.dragStartX, this.width, this.savedY)) {
         this.dragging = true;
         this.relativeGrabX = (float)((int)(var1 - (double)this.x));
         this.relativeGrabY = (float)((int)(var3 - (double)this.dragStartX));
         this.lastMouseX = (float)var1;
         this.lastMouseY = (float)var3;
      }
   }

   public float getY() {
      return this.x;
   }

   public final void onMouseReleased(int var1) {
      if (var1 == 0) {
         this.dragging = false;
      }
   }

   private IntPair transformMouseCoords(int var1, int var2, float var3) {
      double var4 = this.getGuiScale();
      if (var3 <= 0.0F) {
         var3 = (float)var4;
      }

      return new IntPair((int)((double)var1 * var4 / (double)var3), (int)((double)var2 * var4 / (double)var3));
   }

   public String getCategory() {
      return this.category;
   }

   public static void initSnapState() {
      snapHorizontalActive = true;
      snapVerticalActive = true;
      snapHorizontalTimer = new Timer();
      field_Lsg = new Timer();
   }

   private float getWidth() {
      return this.module instanceof HudElementsModule ? UiScaleUtil.getScale() : 2.0F;
   }

   public float getSavedX() {
      return this.width;
   }

   public final void onMouseMove(int var1, int var2, пЪ var3) {
      float var4 = this.getWidth();
      float var5 = this.getX();
      float var6 = this.getSavedY();
      float var7 = (float)var3.getGuiScaleFactor();
      IntPair var8 = this.transformMouseCoords(var1, var2, var4);
      var1 = var8.getFirst();
      var2 = var8.getSecond();
      McContextHolder.mc.gameRenderer.setupOverlayRendering(var4);
      if (this.dragging) {
         this.x = (float)var1 - this.relativeGrabX;
         this.dragStartX = (float)var2 - this.relativeGrabY;
         snapVerticalActive = false;
         snapHorizontalActive = false;
         DraggablePositionManager.positions
            .values()
            .forEach(
               var3x -> {
                  if (var3x.getModule().enabled && var3x.getCategory() != this.getCategory() && var3x.getCategory().contains(snapTagName)) {
                     if (RenderUtil.isPointInRect(
                        (double)this.x, (double)this.dragStartX, 0.0, (double)(var3x.getSavedHeight() - snapThresholdAbove), var5, snapThresholdHorizontal
                     )) {
                        RenderUtil.drawSimpleRoundedRect(0.0F, var3x.getSavedHeight(), var5, 1.0F, 0.0F, -1);
                        this.dragStartX = var3x.getSavedHeight();
                     }

                     if (RenderUtil.isPointInRect(
                        (double)this.x,
                        (double)this.dragStartX,
                        (double)(var3x.getY() + var3x.getSavedX()),
                        (double)var3x.getSavedHeight(),
                        snapOffsetRight,
                        var3x.getHeight()
                     )) {
                        RenderUtil.drawSimpleRoundedRect(var3x.getY() + var3x.getSavedX() + snapOffsetRightX, 0.0F, 1.0F, var6, 0.0F, -1);
                        this.x = var3x.getY() + var3x.getSavedX() + snapLeftThreshold;
                     }

                     if (RenderUtil.isPointInRect(
                        (double)this.x,
                        (double)this.dragStartX,
                        (double)(var3x.getY() - this.width - snapLeftOffset),
                        (double)var3x.getSavedHeight(),
                        snapVerticalThreshold,
                        var3x.getHeight()
                     )) {
                        RenderUtil.drawSimpleRoundedRect(var3x.getY() - snapVerticalOffsetX, 0.0F, 1.0F, var6, 0.0F, -1);
                        this.x = var3x.getY() - this.width - snapVerticalOffsetY;
                     }
                  }
               }
            );
         float var9 = 1.0F;
         float var11 = var5 / 2.0F - var9 / 2.0F;
         float var12 = 0.0F;
         float var13 = y;
         float var15 = 1.0F;
         float var16 = 0.0F;
         float var17 = var6 / 2.0F - var15 / 2.0F;
         float var18 = height;
         if (RenderUtil.isPointInRect((double)var1, (double)var2, (double)(var11 - var13), (double)var12, var9 + var13 * 2.0F, var6)) {
            snapHorizontalActive = true;
            snapHorizontalTimer.reset();
         }

         if (RenderUtil.isPointInRect((double)var1, (double)var2, (double)var16, (double)(var17 - var18), var5, var15 + var18 * 2.0F)) {
            snapVerticalActive = true;
            field_Lsg.reset();
         }

         RenderUtil.drawSimpleRoundedRect(var16, var17, var5, var15, 0.0F, -1);
         RenderUtil.drawSimpleRoundedRect(var11, var12, var9, var6, 0.0F, -1);
         if (snapHorizontalActive && snapVerticalActive) {
            this.dragStartX = var6 / 2.0F - this.getHeight() / 2.0F;
            this.x = var5 / 2.0F - this.getSavedX() / 2.0F;
         }

         if (snapVerticalActive) {
            this.dragStartX = var6 / 2.0F - this.getHeight() / 2.0F;
            if (field_Lsg.hasElapsed(snapHorizontalDelay)) {
               snapVerticalActive = false;
            }

            McContextHolder.mc.gameRenderer.setupOverlayRendering(var7);
            return;
         }

         if (snapHorizontalActive) {
            this.x = var5 / 2.0F - this.getSavedX() / 2.0F;
            if (snapHorizontalTimer.hasElapsed(snapVerticalDelay)) {
               snapHorizontalActive = false;
            }

            McContextHolder.mc.gameRenderer.setupOverlayRendering(var7);
            return;
         }
      }

      boolean var22 = false;
      if (RenderUtil.isPointInRect((double)var1, (double)var2, (double)this.x, (double)this.dragStartX, this.width, this.savedY) && !this.dragging) {
         var22 = true;
      }

      float var10 = var22 ? hoverAlphaTarget : 0.0F;
      float var23 = hoverAlphaLerpSpeed;
      this.hoverAlpha = AnimationUtil.lerpFloat(this.hoverAlpha, var10, var23);
      CustomFontRenderer var24 = FontManager.fontsSize18[13];
      String var25 = hoverTooltipText;
      MatrixStack var14 = new MatrixStack();
      var24.drawString(
         var14,
         var25,
         (double)(this.x + this.width / 2.0F - var24.measureStringWidth(var25) / 2.0F),
         (double)(this.dragStartX + this.savedY + hoverTooltipOffsetY),
         new Color(255, 255, 255, (int)this.hoverAlpha).getRGB()
      );
      if (this.x + this.width > var5) {
         this.x = var5 - this.width;
      }

      if (this.dragStartX + this.savedY > var6) {
         this.dragStartX = var6 - this.savedY;
      }

      if (this.x < 0.0F) {
         this.x = 0.0F;
      }

      if (this.dragStartX < 0.0F) {
         this.dragStartX = 0.0F;
      }

      McContextHolder.mc.gameRenderer.setupOverlayRendering(var7);
   }
}
