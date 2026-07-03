package catlavan.font;

import catlavan.render.GlStateManager;
import catlavan.render.TextureUploader;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.function.Function;
import sg.26$ф;
import sg.26$西;

public final class FontGlyphAtlas implements Function {
   Map glyphMap;
   int textureId = -1;
   BufferedImage image;
   26$ф glyphData;
   26$西 atlasInfo;

   public FontGlyph getGlyphById(int var1) {
      return (FontGlyph)this.glyphMap.get(var1);
   }

   private FontGlyphAtlas(BufferedImage var1, 26$ф var2, 26$西 var3, Map var4) {
      this.image = var1;
      this.glyphData = var2;
      this.atlasInfo = var3;
      this.glyphMap = var4;
   }

   public float getCharWidth(char var1, float var2) {
      FontGlyph var3 = (FontGlyph)this.glyphMap.get(Integer.valueOf(var1));
      return var3 == null ? 0.0F : var3.method9018(var2);
   }

   public void unbindTexture() {
      GlStateManager.setActiveTexture(0);
   }

   public 26$西 getAtlasInfo() {
      return this.atlasInfo;
   }

   public static MsdfFontLoader createBuilder() {
      return new MsdfFontLoader();
   }

   public void bindTexture() {
      if (this.textureId == -1) {
         this.textureId = TextureUploader.method8709(this.image);
      }

      if (this.textureId != -1) {
         GlStateManager.setActiveTexture(this.textureId);
      }
   }

   public 26$ф getGlyphData() {
      return this.glyphData;
   }
}
