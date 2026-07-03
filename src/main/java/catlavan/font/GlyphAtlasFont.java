package catlavan.font;

import catlavan.render.RenderSystem;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.Locale;
import java.util.Map;
import sg.Б2;
import sg.Ф8;
import sg.пВ;

public final class GlyphAtlasFont extends AbstractFontRenderer implements пВ {
   float glyphScale;
   float offsetX;
   float lineHeight;
   float offsetY;
   int italicShiftPixels;
   String field_String;
   int atlasWidth;
   int atlasHeight;
   float baseSize;
   boolean isBold;
   Map glyphMap;

   @Override
   public float getGlyphScale() {
      return this.glyphScale;
   }

   @Override
   public float getOffsetX() {
      return this.offsetX;
   }

   @Override
   public float getTotalLineHeight() {
      return this.lineHeight + this.offsetY;
   }

   @Override
   public float renderGlyph(Ф8 var1, char var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.unbindTexture();
      float var9 = super.renderGlyph(var1, var2, var3, var4, var5, var6, var7, var8) - (float)this.italicShiftPixels;
      this.bindTexture();
      return var9;
   }

   public GlyphAtlasFont(Font var1, char[] var2, float var3, float var4, float var5, boolean var6, float var7) {
      FontRenderContext var8 = new FontRenderContext(var1.getTransform(), true, true);
      double var9 = 0.0;
      double var11 = 0.0;

      for (char var16 : var2) {
         Rectangle2D var17 = var1.getStringBounds(Character.toString(var16), var8);
         var9 = Math.max(var9, var17.getWidth());
         var11 = Math.max(var11, var17.getHeight());
      }

      this.italicShiftPixels = var1.isItalic() ? 5 : 0;
      int var30 = (int)Math.ceil(var9) + 1 + this.italicShiftPixels + 8 + 4;
      int var31 = (int)Math.ceil(var11) + 2 + 8 + 4;
      int var32 = (int)Math.ceil(Math.sqrt((double)var31 * (double)var30 * (double)var2.length));
      this.field_String = var1.getFontName(Locale.ENGLISH);
      this.lineHeight = (float)(var11 * (double)var7);
      this.atlasWidth = var32;
      this.atlasHeight = var32;
      this.baseSize = var3;
      this.offsetX = var4;
      this.offsetY = var5;
      this.glyphScale = var7;
      this.isBold = var6;
      BufferedImage var33 = new BufferedImage(this.atlasHeight, this.atlasWidth, 2);
      Graphics2D var34 = this.createGraphics(var33, var1);
      FontMetrics var18 = var34.getFontMetrics();
      int var19 = var31;
      int var20 = 0;
      int var21 = 0;

      for (char var25 : var2) {
         Б2 var26 = new Б2(this);
         Rectangle2D var27 = var18.getStringBounds(Character.toString(var25), var34);
         var26.йш = (int)var27.getWidth() + 1 + this.italicShiftPixels;
         var26.й0 = (int)var27.getHeight() + 2;
         int var28 = var26.йш + 8;
         int var29 = var26.й0 + 8;
         if (var20 + var28 >= this.atlasHeight) {
            var20 = 0;
            var21 += var19;
         }

         var19 = Math.max(var19, var29);
         var26.йо = var20 + 4;
         var26.й9 = var21 + 4;
         var34.drawString(Character.toString(var25), var26.йо, var26.й9 + var18.getAscent());
         var20 += var28;
         this.glyphMap.put(var25, var26);
      }

      var34.dispose();
      RenderSystem.glObjectLabel(() -> this.uploadTexture(var33));
   }

   @Override
   public float getBaseSize() {
      return this.baseSize;
   }

   static {
      ед = 0;
   }
}
