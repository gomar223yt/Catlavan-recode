package sg;

import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import java.lang.constant.Constable;

public enum Ю7 implements Constable, Comparable {
   Ю7[] $VALUES;
   int pixelSize;
   int glFormat;
   boolean red;
   boolean green;
   boolean blue;
   boolean hasLuminance;
   boolean hasAlpha;
   int offsetRed;
   int offsetGreen;
   int offsetBlue;
   int offsetLuminance;
   int offsetAlpha;
   boolean serializable;
   Ю7 LUMINANCE;
   Ю7 LUMINANCE_ALPHA;
   Ю7 RGB;
   Ю7 RGBA;

   private Ю7(
      int var3,
      int var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      boolean var15
   ) {
      this.pixelSize = var3;
      this.glFormat = var4;
      this.red = var5;
      this.green = var6;
      this.blue = var7;
      this.hasLuminance = var8;
      this.hasAlpha = var9;
      this.offsetRed = var10;
      this.offsetGreen = var11;
      this.offsetBlue = var12;
      this.offsetLuminance = var13;
      this.offsetAlpha = var14;
      this.serializable = var15;
   }

   public int getPixelSize() {
      return this.pixelSize;
   }

   public void setGlPackAlignment() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GlStateManager.pixelStorei(3333, this.getPixelSize());
   }

   public void setGlUnpackAlignment() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GlStateManager.pixelStorei(3317, this.getPixelSize());
   }

   public int getGlFormat() {
      return this.glFormat;
   }

   public boolean hasAlpha() {
      return this.hasAlpha;
   }

   public int getOffsetAlpha() {
      return this.offsetAlpha;
   }

   public boolean hasLuminanceOrAlpha() {
      return this.hasLuminance || this.hasAlpha;
   }

   public int getOffsetAlphaBits() {
      return this.hasLuminance ? this.offsetLuminance : this.offsetAlpha;
   }

   public boolean isSerializable() {
      return this.serializable;
   }

   private static Ю7 fromChannelCount(int var0) {
      switch (var0) {
         case 1:
            return LUMINANCE;
         case 2:
            return LUMINANCE_ALPHA;
         case 3:
            return RGB;
         case 4:
         default:
            return RGBA;
      }
   }

   public static void 必П() {
      RGBA = new Ю7(4, 6408, true, true, true, false, true, 0, 8, 16, 255, 24, true);
      RGB = new Ю7(3, 6407, true, true, true, false, false, 0, 8, 16, 255, 255, true);
      LUMINANCE_ALPHA = new Ю7(2, 6410, false, false, false, true, true, 255, 255, 255, 0, 8, true);
      LUMINANCE = new Ю7(1, 6409, false, false, false, true, false, 0, 0, 0, 0, 255, true);
      $VALUES = $values();
   }
}
