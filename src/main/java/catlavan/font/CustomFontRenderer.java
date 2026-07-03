package catlavan.font;

import catlavan.render.MatrixStack;
import catlavan.render.ShaderManager;
import catlavan.util.ColorUtil;
import catlavan.util.MathUtil;
import java.awt.Color;
import java.awt.Font;
import java.lang.constant.Constable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import sg.Ф8;
import sg.ж诶;
import sg.щЖ;
import sg.弟6;

public final class CustomFontRenderer implements Constable, Comparable {
   FontGlyphAtlas stbFont;
   boolean glFontReady;
   static String iconFontName;
   static String iconFontNameAlt;
   static String iconFontClass;
   static String scaleKey;
   static float defaultScale = 0.5F;
   static String matrixKey;
   static String alphaKey;
   static String smoothKey;
   static String colorKey;
   GlyphAtlasFont bitmapFont;
   static String ICON_FONT_KEYWORD = "icon";
   String PENUS_FONT_KEYWORD;
   float fontHeight;
   float fontScale;
   static float GLOBAL_SCALE = 0.5F;
   static float HALF_SCALE = 0.5F;
   float charSpacing;
   static String MC_FORMAT_CHARS;
   String MC_FORMAT_CHARS_ALT;
   String formatCharsDisplay;
   float ascent;
   double shadowOffsetX;
   double shadowOffsetY;
   double shadowLeft;
   double shadowRight;
   double shadowTop;
   double shadowBottom;
   static Map fontCache;
   static Set missingFonts;
   static float CHAR_SPACING_SCALE = 0.5F;

   void beginRender() {
      if (this.stbFont != null && !this.glFontReady) {
         ShaderManager.blurTestShader.bindProgram();
         ShaderManager.blurTestShader.setUniformInts(iconFontName, 0);
         ShaderManager.blurTestShader.setUniformFloats(iconFontNameAlt, this.stbFont.getGlyphData().诶诶(), this.stbFont.getGlyphData().诶ы());
         ShaderManager.blurTestShader.setUniformFloats(iconFontClass, this.stbFont.getGlyphData().诶l());
         ShaderManager.blurTestShader.setUniformFloats(scaleKey, defaultScale);
         ShaderManager.blurTestShader.setUniformFloats(matrixKey, 0.0F);
         ShaderManager.blurTestShader.setUniformInts(alphaKey, 0);
         ShaderManager.blurTestShader.setUniformFloats(smoothKey, 0.0F);
         ShaderManager.blurTestShader.setUniformFloats(colorKey, 1.0F, 1.0F, 1.0F, 1.0F);
         this.stbFont.bindTexture();
         this.glFontReady = true;
      }
   }

   public float getTextWidth(щЖ var1) {
      float var2 = 0.0F;

      for (щЖ var4 : var1.getSiblings()) {
         for (щЖ var6 : var4.getSiblings()) {
            String var7 = var6.getString();
            var2 += this.measureStringWidth(var7);
         }

         if (var4.getSiblings().size() <= 1) {
            String var9 = ж诶.getTextWithoutFormattingCodes(var4.getString());
            var2 += this.measureStringWidth(var9);
         }
      }

      if (var1.getSiblings().isEmpty()) {
         String var8 = ж诶.getTextWithoutFormattingCodes(var1.getString());
         var2 += this.measureStringWidth(var8);
      }

      return var2;
   }

   public void drawString(MatrixStack var1, String var2, double var3, double var5, int var7) {
      FontDrawUtil.drawString(var1, this, var2, var3, var5, var7);
   }

   public float getFontHeight() {
      return this.stbFont == null ? this.bitmapFont.getFontScale() : this.stbFont.getAtlasInfo().l() * this.getScaleFactor();
   }

   private static boolean isSpecialFont(String var0) {
      String var1 = var0.toLowerCase(Locale.ENGLISH);
      return var1.contains(ICON_FONT_KEYWORD) || var1.contains(PENUS_FONT_KEYWORD);
   }

   public CustomFontRenderer(String var1, int var2, float var3, float var4, float var5, boolean var6, 弟6 var7) {
      this(var1, var2, var3, var4, var5, var6, var7, false);
   }

   public float getScaledHeight() {
      return this.fontHeight;
   }

   private float getScaleFactor() {
      return this.fontScale * GLOBAL_SCALE;
   }

   public void drawStringWithShadow(MatrixStack var1, String var2, double var3, double var5, int var7) {
      FontDrawUtil.drawCenteredXString(var1, this, var2, var3, var5, var7);
   }

   void endRender() {
      if (this.glFontReady) {
         this.stbFont.unbindTexture();
         ShaderManager.blurTestShader.unbindProgram();
         this.glFontReady = false;
      }
   }

   private static float getStringWidth(String var0, int var1) {
      return HALF_SCALE / (float)method7168(var0, var1);
   }

   public float renderChar(Ф8 var1, char var2, float var3, float var4, boolean var5, boolean var6, float var7, float var8, float var9, float var10) {
      if (this.stbFont == null) {
         return this.bitmapFont.renderGlyph(var1, var2, var3, var4, var7, var8, var9, var10);
      } else {
         FontGlyph var11 = this.stbFont.getGlyphById(var2);
         if (var11 == null) {
            var11 = this.stbFont.getGlyphById(63);
         }

         if (var11 == null) {
            return this.charSpacing;
         } else {
            ShaderManager.blurTestShader.setUniformFloats(MC_FORMAT_CHARS, var7, var8, var9, var10);
            float var12 = var4 + this.stbFont.getAtlasInfo().п() * this.getScaleFactor();
            return var11.render(var1, this.getScaleFactor(), var3, var12, 0.0F) + this.charSpacing;
         }
      }
   }

   private static int method7168(String var0, int var1) {
      return !isSpecialFont(var0) && var1 <= 18 ? 2 : 1;
   }

   public void drawITextWithShadow(MatrixStack var1, щЖ var2, double var3, double var5, int var7) {
      FontDrawUtil.drawComponentCenteredXVoid(var1, this, var2, var3, var5, var7);
   }

   public float measureStringWidth(String var1) {
      if (this.stbFont == null) {
         float var5 = 0.0F;

         for (int var6 = 0; var6 < var1.length(); var6++) {
            char var7 = var1.charAt(var6);
            if (var7 == 167 && var6 + 1 < var1.length() && MC_FORMAT_CHARS_ALT.indexOf(var1.toLowerCase(Locale.ENGLISH).charAt(var6 + 1)) != -1) {
               var6++;
            } else {
               var5 += this.bitmapFont.getCharWidth(var7) + this.bitmapFont.getOffsetX();
            }
         }

         return (var5 - this.bitmapFont.getOffsetX()) * this.bitmapFont.getGlyphScale();
      } else {
         float var2 = 0.0F;

         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (var4 == 167 && var3 + 1 < var1.length() && formatCharsDisplay.indexOf(var1.toLowerCase(Locale.ENGLISH).charAt(var3 + 1)) != -1) {
               var3++;
            } else {
               var2 += this.stbFont.getCharWidth(var4, this.getScaleFactor()) + this.charSpacing;
            }
         }

         return var2 > 0.0F ? var2 - this.charSpacing : 0.0F;
      }
   }

   public void drawITextFloat(MatrixStack var1, щЖ var2, float var3, float var4, int var5) {
      float var6 = 0.0F;

      for (щЖ var8 : var2.getSiblings()) {
         for (щЖ var10 : var8.getSiblings()) {
            String var11 = var10.getString();
            if (var10.getStyle().getColor() != null) {
               this.drawString(
                  var1, var11, (double)(var3 + var6), (double)var4, ColorUtil.setAlpha(ColorUtil.parseHexColor(var10.getStyle().getColor().getHex()), var5)
               );
            } else {
               this.drawString(var1, var11, (double)(var3 + var6), (double)var4, ColorUtil.setAlpha(Color.WHITE.getRGB(), var5));
            }

            var6 += this.measureStringWidth(var11);
         }

         if (var8.getSiblings().size() <= 1) {
            String var13 = ж诶.getTextWithoutFormattingCodes(var8.getString());
            this.drawString(
               var1,
               var13,
               (double)(var3 + var6),
               (double)var4,
               ColorUtil.setAlpha(var8.getStyle().getColor() == null ? Color.WHITE.getRGB() : var8.getStyle().getColor().getColor(), var5)
            );
            var6 += this.measureStringWidth(var13);
         }
      }

      if (var2.getSiblings().isEmpty()) {
         String var12 = ж诶.getTextWithoutFormattingCodes(var2.getString());
         this.drawString(
            var1,
            var12,
            (double)(var3 + var6),
            (double)var4,
            ColorUtil.setAlpha(var2.getStyle().getColor() == null ? Color.WHITE.getRGB() : var2.getStyle().getColor().getColor(), var5)
         );
      }
   }

   public float getTotalHeight() {
      return this.stbFont == null ? this.bitmapFont.getTotalLineHeight() : this.getFontHeight() + this.ascent;
   }

   public void drawStringCentered(MatrixStack var1, String var2, double var3, double var5, int var7) {
      FontDrawUtil.drawStringWithShadowAlt(var1, this, var2, var3, var5, var7);
   }

   private static String stripExtension(String var0) {
      int var1 = var0.lastIndexOf(46);
      return var1 > 0 ? var0.substring(0, var1) : var0;
   }

   public void drawStringShadowed(MatrixStack var1, String var2, double var3, double var5, int var7) {
      Color var8 = new Color(0, 0, 0, 128);
      var3 = MathUtil.roundToStep(var3, shadowOffsetX);
      var5 = MathUtil.roundToStep(var5, shadowOffsetY);
      FontDrawUtil.drawString(var1, this, var2, var3 - shadowLeft, var5, var8.getRGB());
      FontDrawUtil.drawString(var1, this, var2, var3 + shadowRight, var5, var8.getRGB());
      FontDrawUtil.drawString(var1, this, var2, var3, var5 - shadowTop, var8.getRGB());
      FontDrawUtil.drawString(var1, this, var2, var3, var5 + shadowBottom, var8.getRGB());
      this.drawString(var1, var2, var3, var5, var7);
   }

   public void drawITextShadow(MatrixStack var1, щЖ var2, double var3, double var5, int var7) {
      FontDrawUtil.drawComponentLeft(var1, this, var2, var3, var5, var7);
   }

   public void drawStringCenteredX(MatrixStack var1, String var2, double var3, double var5, int var7) {
      this.drawStringShadowed(var1, var2, var3 - (double)(this.measureStringWidth(var2) / 2.0F), var5, var7);
   }

   public void drawITextCentered(MatrixStack var1, щЖ var2, double var3, double var5, int var7) {
      FontDrawUtil.drawComponentRaw(var1, this, var2, var3, var5, false, var7);
   }

   public static void initFontCache() {
      fontCache = new HashMap();
      missingFonts = new HashSet();
   }

   private static synchronized FontGlyphAtlas loadFont(String var0) {
      FontGlyphAtlas var1 = (FontGlyphAtlas)fontCache.get(var0);
      if (var1 != null) {
         return var1;
      } else if (missingFonts.contains(var0)) {
         return null;
      } else {
         FontGlyphAtlas var2 = FontGlyphAtlas.createBuilder().withImagePath(var0).withJsonPath(var0).load();
         if (var2 == null) {
            String var3 = var0.toLowerCase(Locale.ENGLISH);
            if (!var3.equals(var0)) {
               var2 = FontGlyphAtlas.createBuilder().withImagePath(var3).withJsonPath(var3).load();
            }
         }

         if (var2 == null) {
            missingFonts.add(var0);
            return null;
         } else {
            fontCache.put(var0, var2);
            return var2;
         }
      }
   }

   private static char[] getCharRange(弟6 var0) {
      int[] var1 = var0.Щ();
      char[] var2 = new char[var1[1] - var1[0] + var1[3] - var1[2]];
      int var3 = 0;

      for (byte var4 = 0; var4 <= 2; var4 += 2) {
         for (int var5 = var1[var4]; var5 <= var1[var4 + 1] - 1; var5++) {
            var2[var3++] = (char)var5;
         }
      }

      return var2;
   }

   public void drawIText(MatrixStack var1, щЖ var2, double var3, double var5, int var7) {
      FontDrawUtil.drawComponentCenteredX(var1, this, var2, var3, var5, var7);
   }

   public CustomFontRenderer(String var1, int var2, float var3, float var4, float var5, boolean var6, 弟6 var7, boolean var8) {
      this.fontScale = (float)var2;
      this.ascent = var5;
      this.charSpacing = var4 * CHAR_SPACING_SCALE;
      FontGlyphAtlas var9 = loadFont(stripExtension(var1));
      if (var9 != null) {
         this.stbFont = var9;
         this.bitmapFont = null;
         this.fontHeight = 1.0F;
      } else {
         char[] var10 = getCharRange(var7);
         int var11 = method7168(var1, var2);
         float var12 = getStringWidth(var1, var2);
         Font var13 = var8
            ? AbstractFontRenderer.loadFontFromFile(var1, 0, getFontSize(var1, var2))
            : AbstractFontRenderer.loadFontFromResource(var1, 0, getFontSize(var1, var2));
         this.stbFont = null;
         this.bitmapFont = new GlyphAtlasFont(var13, var10, var3 * (float)var11, var4 * (float)var11, var5, var6, var12);
         this.fontHeight = this.bitmapFont.getGlyphScale();
      }
   }

   private static int getFontSize(String var0, int var1) {
      return Math.max(1, var1 * method7168(var0, var1));
   }

   static {
      Гв = 0.0F;
      АЪ = 0;
      Ая = 0;
   }
}
