package catlavan.gui.hud;

import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.util.AnimationUtil;
import catlavan.util.ColorUtil;
import sg.УХ;
import sg.до;
import sg.кШ;
import sg.мЕ;

final class ToastNotification implements Runnable {
   long creationTime = System.currentTimeMillis();
   long duration;
   boolean dismissed;
   float alpha;
   static float MAX_ALPHA = 0.01F;
   String title;
   до iconLocation;
   мЕ itemStack;
   Integer color;
   String subtitle;
   static long MIN_DURATION_MS = 250L;
   Boolean booleanValue;
   static float MIN_WIDTH = 95.0F;
   static float ICON_TEXT_PADDING = 23.0F;
   static float TEXT_ICON_GAP = 22.0F;
   static float RIGHT_PADDING = 8.0F;
   float posY;
   float iconOffsetX;
   float iconScale;
   float iconWidth;
   float iconHeight;
   String DEFAULT_ICON_TEXT;
   static float textOffsetX = 5.0F;
   static float textOffsetY = 6.0F;
   float boolAlpha;
   float bgWidth;
   float bgHeight;
   String BOOL_TRUE_LABEL;
   String BOOL_FALSE_LABEL;
   float boolLabelOffsetY;
   static float FADE_OUT_SPEED = 13.0F;
   static float FADE_IN_SPEED = 11.0F;
   boolean initialized;
   static float SLIDE_INITIAL_OFFSET = 3.0F;
   float slideY;
   static float SLIDE_OUT_OFFSET = 3.5F;
   static float SLIDE_SPEED = 12.0F;
   static float ALPHA_THRESHOLD = 0.01F;
   static float CONTENT_X_OFFSET = 8.0F;
   static float CONTENT_Y_OFFSET = 7.6F;
   static float TITLE_X_OFFSET = 23.0F;
   static float TITLE_Y_OFFSET = 13.0F;
   static float COMPUTED_WIDTH_OFFSET = 20.0F;
   static float BG_OUTER_WIDTH = 25.0F;
   static float BG_OUTER_HEIGHT = 6.0F;
   static float BG_INNER_X_OFFSET = 0.5F;
   static float BG_INNER_Y_OFFSET = 0.5F;
   static float BG_INNER_WIDTH = 24.0F;
   static float BG_INNER_HEIGHT = 6.0F;
   static float BG_BAR_Y_OFFSET = 6.0F;
   static float BG_BAR_HEIGHT = 12.0F;

   private boolean isExpired() {
      boolean var1 = System.currentTimeMillis() - this.creationTime >= this.duration;
      return (this.dismissed || var1) && this.alpha <= MAX_ALPHA;
   }

   private ToastNotification(String var1, до var2, мЕ var3, Integer var4, String var5, long var6, Boolean var8) {
      this.title = var1 == null ? "" : var1;
      this.iconLocation = var2;
      this.itemStack = var3 == null ? мЕ.EMPTY : var3;
      this.color = var4;
      this.subtitle = var5;
      this.duration = Math.max(MIN_DURATION_MS, var6);
      this.booleanValue = var8;
      CustomFontRenderer var9 = NotificationRenderer.getFallbackFont();
      float var10 = var9 == null ? 0.0F : var9.measureStringWidth(this.title);
      this.posY = Math.max(MIN_WIDTH, ICON_TEXT_PADDING + var10 + TEXT_ICON_GAP + RIGHT_PADDING);
   }

   private void renderIcon(MatrixStack var1, float var2, float var3, float var4, int var5) {
      if (!this.itemStack.isEmpty()) {
         кШ.О(this.itemStack, var2 - iconOffsetX, var3 + 1.0F, true, true, iconScale, var4);
      } else if (this.iconLocation != null) {
         RenderUtil.drawTextureColored(this.iconLocation, var2, var3, iconWidth, iconHeight, NotificationRenderer.applyAlpha(-1, var4));
      } else {
         CustomFontRenderer var6 = NotificationRenderer.getActiveFont();
         if (var6 != null) {
            String var7 = this.subtitle;
            if (var7 == null || var7.isEmpty()) {
               var7 = DEFAULT_ICON_TEXT;
            }

            var6.drawStringWithShadow(var1, var7, (double)(var2 + textOffsetX), (double)(var3 + textOffsetY), NotificationRenderer.applyAlpha(var5, var4));
         }
      }
   }

   private void renderBackground(MatrixStack var1, float var2, float var3, float var4, float var5, int var6) {
      int var7 = ColorUtil.method5926(26, 26, 28, 255);
      int var8 = ColorUtil.adjustBrightness(var6, boolAlpha);
      int var9 = ColorUtil.method5926(22, 22, 23, 255);
      int var11 = ColorUtil.lerpColorsF(var7, var8, var5);
      int var12 = ColorUtil.lerpColorsF(var9, var6, var5);
      RenderUtil.drawCircle(var2, var3, bgWidth, NotificationRenderer.applyAlpha(var11, var4));
      RenderUtil.drawCircle(var2, var3, bgHeight, NotificationRenderer.applyAlpha(var12, var4));
      if (this.booleanValue != null) {
         CustomFontRenderer var13 = FontManager.fontsSize18[14] != null ? FontManager.fontsSize18[14] : NotificationRenderer.getFallbackFont();
         if (var13 != null) {
            String var14 = this.booleanValue ? BOOL_TRUE_LABEL : BOOL_FALSE_LABEL;
            var13.drawStringWithShadow(var1, var14, (double)var2, (double)(var3 + boolLabelOffsetY), NotificationRenderer.applyAlpha(-1, var4));
         }
      }
   }

   private void render(MatrixStack var1, float var2, float var3) {
      boolean var4 = this.dismissed || System.currentTimeMillis() - this.creationTime >= this.duration;
      float var5 = var4 ? 0.0F : 1.0F;
      this.alpha = AnimationUtil.lerpFloat(this.alpha, var5, var4 ? FADE_OUT_SPEED : FADE_IN_SPEED);
      if (!this.initialized) {
         this.slideY = var3 - SLIDE_INITIAL_OFFSET;
         this.initialized = true;
      }

      float var6 = var4 ? var3 - SLIDE_OUT_OFFSET : var3;
      this.slideY = AnimationUtil.lerpFloat(this.slideY, var6, SLIDE_SPEED);
      float var7 = УХ.clamp(this.alpha, 0.0F, 1.0F);
      if (!(var7 <= ALPHA_THRESHOLD)) {
         float var8 = this.booleanValue == null ? 1.0F : (this.booleanValue ? 1.0F : 0.0F);
         int var9 = this.getDisplayColor();
         int var10 = ColorUtil.lerpColorsF(NotificationRenderer.COLOR_BG_DARKER, NotificationRenderer.COLOR_BG_MID, var8);
         int var11 = ColorUtil.lerpColorsF(NotificationRenderer.COLOR_BG_LIGHT, var9, var8);
         int var12 = ColorUtil.lerpColorsF(NotificationRenderer.COLOR_TEXT, -1, var8);
         float var13 = this.getComputedWidth();
         this.renderProgressBar(var2, this.slideY, var13, var7, var10, var11);
         this.renderIcon(var1, var2 + CONTENT_X_OFFSET, this.slideY + CONTENT_Y_OFFSET - 1.0F, var7, var9);
         this.renderTitle(var1, var2 + TITLE_X_OFFSET, this.slideY + TITLE_Y_OFFSET - 1.0F, var7, var12);
      }
   }

   private float getComputedWidth() {
      return this.posY - COMPUTED_WIDTH_OFFSET;
   }

   private void renderTitle(MatrixStack var1, float var2, float var3, float var4, int var5) {
      CustomFontRenderer var6 = NotificationRenderer.getFallbackFont();
      if (var6 != null) {
         var6.drawString(var1, this.title, (double)var2, (double)var3, NotificationRenderer.applyAlpha(var5, var4));
      }
   }

   private void dismiss() {
      this.dismissed = true;
   }

   private void renderProgressBar(float var1, float var2, float var3, float var4, int var5, int var6) {
      RenderUtil.drawSimpleRoundedRect(
         var1, var2, var3, BG_OUTER_WIDTH, BG_OUTER_HEIGHT, NotificationRenderer.applyAlpha(NotificationRenderer.COLOR_BG_DARK, var4)
      );
      RenderUtil.drawSimpleRoundedRect(
         var1 + BG_INNER_X_OFFSET, var2 + BG_INNER_Y_OFFSET, var3 - 1.0F, BG_INNER_WIDTH, BG_INNER_HEIGHT, NotificationRenderer.applyAlpha(var5, var4)
      );
      RenderUtil.drawSimpleRoundedRect(var1, var2 + BG_BAR_Y_OFFSET, 2.0F, BG_BAR_HEIGHT, 1.0F, NotificationRenderer.applyAlpha(var6, var4));
   }

   private int getDisplayColor() {
      return this.color != null && this.color != -1 ? ColorUtil.setAlpha(this.color, 255) : ColorUtil.setAlpha(ColorUtil.getDefaultColor(0.0F), 255);
   }

   static {
      Жш = 0.0F;
      Ж0 = 0.0F;
      ЖД = 0.0F;
      Ж4 = 0.0F;
      Жэ = 0.0F;
      ЖБ = 0.0F;
      ЖВ = 0.0F;
   }
}
