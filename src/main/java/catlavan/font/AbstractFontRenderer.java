package catlavan.font;

import S5iauy.Xe8;
import catlavan.render.GlStateManager;
import catlavan.render.TextureUploader;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import sg.Б2;
import sg.ЖБ;
import sg.Ф8;
import sg.Я3;
import sg.лМ;
import sg.пВ;

public abstract class AbstractFontRenderer implements пВ {
   float scale;
   Map glyphMap = new HashMap();
   static String PATH_SRC = "src";
   static String PATH_MAIN = "main";
   static String PATH_RESOURCES = "resources";
   static String PATH_ASSETS = "assets";
   static String PATH_MINECRAFT = "minecraft";
   static String PATH_CATLAVAN = "catlavan";
   static String PATH_FONT = "font";
   static String PATH_BIN = "bin";
   static String PATH_BIN_MAIN = "main";
   static String PATH_BIN_ASSETS = "assets";
   static String PATH_BIN_MINECRAFT = "minecraft";
   static String PATH_BIN_CATLAVAN = "catlavan";
   static String PATH_BIN_FONT = "font";
   int textureId;
   int textureWidth;
   int textureHeight;
   boolean antialiased;
   String field_String;
   String fallbackFontName;
   ЖБ bufferBuilder;
   Я3 tessellator;
   static String FONT_RESOURCE_PREFIX = "/assets/minecraft/catlavan/font/";
   static String WINDOWS_FONTS_PATH;

   public abstract float getBaseSize();

   public float getFontScale() {
      return this.scale;
   }

   public abstract float getTotalLineHeight();

   public float getStringWidth(String var1) {
      if (var1 == null) {
         return 0.0F;
      } else {
         float var2 = 0.0F;
         float var3 = this.getOffsetX();

         for (int var4 = 0; var4 < var1.length(); var4++) {
            var2 += this.getCharWidth(var1.charAt(var4)) + var3;
         }

         return (var2 - var3) * this.getGlyphScale();
      }
   }

   public abstract float getOffsetX();

   private static InputStream openFontStream(String var0, String var1) {
      InputStream var2 = FontManager.class.getResourceAsStream(var0);
      if (var2 != null) {
         return var2;
      } else {
         Path var3 = Path.of(PATH_SRC, PATH_MAIN, PATH_RESOURCES, PATH_ASSETS, PATH_MINECRAFT, PATH_CATLAVAN, PATH_FONT, var1);
         if (Files.exists(var3)) {
            return Files.newInputStream(var3);
         } else {
            Path var4 = Path.of(PATH_BIN, PATH_BIN_MAIN, PATH_BIN_ASSETS, PATH_BIN_MINECRAFT, PATH_BIN_CATLAVAN, PATH_BIN_FONT, var1);
            return Files.exists(var4) ? Files.newInputStream(var4) : null;
         }
      }
   }

   public final void bindTexture() {
      GlStateManager.setActiveTexture(0);
   }

   public float getCharWidth(char var1) {
      Б2 var2 = (Б2)this.glyphMap.get(var1);
      return var2 != null ? (float)var2.йш + this.getBaseSize() : 0.0F;
   }

   public final void unbindTexture() {
      GlStateManager.setActiveTexture(this.textureId);
   }

   public abstract float getGlyphScale();

   public final Graphics2D createGraphics(BufferedImage var1, Font var2) {
      Graphics2D var3 = var1.createGraphics();
      var3.setFont(var2);
      var3.setComposite(AlphaComposite.Src);
      var3.setColor(new Color(255, 255, 255, 0));
      var3.fillRect(0, 0, this.textureWidth, this.textureHeight);
      var3.setColor(Color.WHITE);
      if (this.antialiased) {
         var3.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         var3.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
         var3.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
         var3.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var3.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var3.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
      }

      return var3;
   }

   public final String getFontName() {
      return this.field_String;
   }

   public static final Font loadFontFromFile(String var0, int var1, int var2) {
      Object var3 = null;
      InputStream var4 = Files.newInputStream(new File(Xe8.弟<"makeConcatWithConstants">(var0)).toPath());
      var3 = Font.createFont(0, var4).deriveFont(var1, (float)var2);
      if (var4 != null) {
         var4.close();
      }

      if (var3 == null) {
         var3 = new Font(fallbackFontName, var1, Math.max(1, var2));
      }

      return var3.deriveFont(var1, (float)Math.max(1, var2));
   }

   public float renderGlyph(Ф8 var1, char var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      Б2 var9 = (Б2)this.glyphMap.get(var2);
      if (var9 == null) {
         return 0.0F;
      } else {
         float var10 = (float)var9.йо / (float)this.textureWidth;
         float var11 = (float)var9.й9 / (float)this.textureHeight;
         float var12 = (float)var9.йш / (float)this.textureWidth;
         float var13 = (float)var9.й0 / (float)this.textureHeight;
         float var14 = (float)var9.йш + this.getBaseSize();
         float var15 = (float)var9.й0;
         bufferBuilder.begin(7, лМ.POSITION_COLOR_TEX);
         bufferBuilder.Х(var1, var3, var4 + var15, 0.0F).Х(var5, var6, var7, var8).tex(var10, var11 + var13).endVertex();
         bufferBuilder.Х(var1, var3 + var14, var4 + var15, 0.0F).Х(var5, var6, var7, var8).tex(var10 + var12, var11 + var13).endVertex();
         bufferBuilder.Х(var1, var3 + var14, var4, 0.0F).Х(var5, var6, var7, var8).tex(var10 + var12, var11).endVertex();
         bufferBuilder.Х(var1, var3, var4, 0.0F).Х(var5, var6, var7, var8).tex(var10, var11).endVertex();
         tessellator.draw();
         return var14 + this.getOffsetX();
      }
   }

   protected final void uploadTexture(BufferedImage var1) {
      this.textureId = TextureUploader.method8709(var1);
   }

   public static final Font loadFontFromResource(String var0, int var1, int var2) {
      String var3 = FONT_RESOURCE_PREFIX.concat(var0);
      Font var4 = null;
      InputStream var5 = openFontStream(var3, var0);
      if (var5 != null) {
         var4 = Font.createFont(0, var5).deriveFont(var1, (float)var2);
      }

      if (var5 != null) {
         var5.close();
      }

      if (var4 == null) {
         var4 = new Font(WINDOWS_FONTS_PATH, var1, Math.max(1, var2));
      }

      return var4.deriveFont(var1, (float)Math.max(1, var2));
   }

   static {
      ЬЯ = "C:/Windows/Fonts/\u0001";
   }
}
