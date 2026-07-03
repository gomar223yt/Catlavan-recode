package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import java.nio.Buffer;
import java.util.Properties;
import org.lwjgl.opengl.GL11;
import sg.8в;
import sg._ч;
import sg.Т3;
import sg.до;

public class AnimatedTextureData implements RenderSorterInterface {
   public AnimatedTextureData(String var1, byte[] var2, String var3, до var4, int var5, int var6, int var7, int var8, Properties var9) {
      this.Ъч = null;
      this.Ъо = null;
      this.8 = null;
      this.кп = -1;
      this.кЬ = 0;
      this.к7 = 0;
      this.къ = 0;
      this.кТ = 0;
      this.й = null;
      this.к5 = 0;
      this.ЪЧ = false;
      this.к6 = 0;
      this.я = null;
      this.к = null;
      this.ы = null;
      this.Ъп = true;
      this.ЪЬ = true;
      this.Ъч = var1;
      this.Ъо = var3;
      this.8 = var4;
      this.кЬ = var5;
      this.к7 = var6;
      this.къ = var7;
      this.кТ = var8;
      int var10 = var7 * var8 * 4;
      if (var2.length % var10 != 0) {
         Config.warn("Invalid animated texture length: " + var2.length + ", frameWidth: " + var7 + ", frameHeight: " + var8);
      }

      this.к = var2;
      int var11 = var2.length / var10;
      if (var9.get("tile.0") != null) {
         for (int var12 = 0; var9.get("tile." + var12) != null; var12++) {
            var11 = var12 + 1;
         }
      }

      String var20 = (String)var9.get("duration");
      int var13 = Math.max(Config.parseInt(var20, 1), 1);
      this.й = new 8в[var11];

      for (int var14 = 0; var14 < this.й.length; var14++) {
         String var15 = (String)var9.get("tile." + var14);
         int var16 = Config.parseInt(var15, var14);
         String var17 = (String)var9.get("duration." + var14);
         int var18 = Math.max(Config.parseInt(var17, var13), 1);
         8в var19 = new 8в(var16, var18);
         this.й[var14] = var19;
      }

      this.ЪЧ = Config.method2341(var9.getProperty("interpolate"), false);
      this.к6 = Config.parseInt(var9.getProperty("skip"), 0);
      if (this.ЪЧ) {
         this.я = _ч.createDirectByteBuffer(var10);
      }
   }

   public int getFrameCount() {
      return this.й.length;
   }

   public до method4549() {
      return this.8;
   }

   public boolean advanceFrame() {
      8в var1 = this.method8213();
      if (var1 == null) {
         return false;
      } else {
         var1.Жц++;
         if (var1.Жц < var1.Ж西) {
            return this.ЪЧ;
         } else {
            var1.Жц = 0;
            this.к5++;
            if (this.к5 >= this.й.length) {
               this.к5 = 0;
            }

            return true;
         }
      }
   }

   public String getTextureName() {
      return this.Ъо;
   }

   public boolean isActive() {
      return this.Ъп;
   }

   private void method9227(8в var1, 8в var2, double var3) {
      int var5 = this.къ * this.кТ * 4;
      int var6 = var5 * var1.Жу;
      if (var6 + var5 <= this.ы.limit()) {
         int var7 = var5 * var2.Жу;
         if (var7 + var5 <= this.ы.limit()) {
            ((Buffer)this.я).clear();

            for (int var8 = 0; var8 < var5; var8++) {
               int var9 = this.ы.get(var6 + var8) & 255;
               int var10 = this.ы.get(var7 + var8) & 255;
               int var11 = this.method5972(var9, var10, var3);
               byte var12 = (byte)var11;
               this.я.put(var12);
            }

            ((Buffer)this.я).flip();
            GlStateManager.setActiveTexture(this.кп);
            TextureUtils.setupPixelUnpackAlignment();
            GL11.glTexSubImage2D(3553, 0, this.кЬ, this.к7, this.къ, this.кТ, 6408, 5121, this.я);
         }
      }
   }

   public 8в method5296(int var1) {
      if (this.й.length <= 0) {
         return null;
      } else {
         if (var1 < 0 || var1 >= this.й.length) {
            var1 = 0;
         }

         return this.й[var1];
      }
   }

   public void uploadFrame() {
      if (this.ЪЬ) {
         if (this.кп < 0) {
            Т3 var1 = TextureUtils.getOrLoadTexture(this.8);
            if (var1 == null) {
               this.ЪЬ = false;
               return;
            }

            this.кп = var1.getGlTextureId();
         }

         if (this.ы == null) {
            this.ы = _ч.createDirectByteBuffer(this.к.length);
            this.ы.put(this.к);
            ((Buffer)this.ы).flip();
            this.к = null;
         }

         this.Ъп = SmartAnimationTracker.isSmartAnimationsActive() ? SmartAnimationTracker.isTileActive(this.кп) : true;
         if (this.advanceFrame() && this.Ъп) {
            int var7 = this.къ * this.кТ * 4;
            8в var2 = this.method8213();
            if (var2 != null) {
               int var3 = var7 * var2.Жу;
               if (var3 + var7 <= this.ы.limit()) {
                  if (!this.ЪЧ || var2.Жц <= 0) {
                     ((Buffer)this.ы).position(var3);
                     GlStateManager.setActiveTexture(this.кп);
                     TextureUtils.setupPixelUnpackAlignment();
                     GL11.glTexSubImage2D(3553, 0, this.кЬ, this.к7, this.къ, this.кТ, 6408, 5121, this.ы);
                  } else if (this.к6 <= 1 || var2.Жц % this.к6 == 0) {
                     8в var4 = this.method5296(this.к5 + 1);
                     double var5 = 1.0 * (double)var2.Жц / (double)var2.Ж西;
                     this.method9227(var2, var4, var5);
                  }
               }
            }
         }
      }
   }

   public String getPath() {
      return this.Ъч;
   }

   public 8в method8213() {
      return this.method5296(this.к5);
   }

   private int method5972(int var1, int var2, double var3) {
      return (int)((double)var1 * (1.0 - var3) + (double)var2 * var3);
   }
}
