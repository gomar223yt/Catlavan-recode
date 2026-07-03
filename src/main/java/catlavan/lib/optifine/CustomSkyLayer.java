package catlavan.lib.optifine;

import catlavan.config.PropertyValueParser;
import catlavan.render.GlStateManager;
import catlavan.render.MatrixStack;
import catlavan.render.ShaderRenderFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.function.Function;
import sg.1У;
import sg.lщ;
import sg.Вг;
import sg.ЖБ;
import sg.ЪЮ;
import sg.Я3;
import sg.лМ;
import sg.ля;
import sg.у6;
import sg.цМ;
import sg.西ж;

public class CustomSkyLayer implements Function {
   public boolean method4132(String var1) {
      if (this.х == null) {
         Config.warn("No source texture: " + var1);
         return false;
      } else {
         this.х = TextureUtils.resolveRelativePath(this.х, TextureUtils.getParentPath(var1));
         if (this.юМ >= 0 && this.юс >= 0 && this.юм >= 0) {
            int var2 = this.wrapTime(this.юс - this.юМ);
            if (this.юР < 0) {
               this.юР = this.wrapTime(this.юм - var2);
               if (this.isTimeInRange(this.юР, this.юМ, this.юс)) {
                  this.юР = this.юс;
               }
            }

            int var3 = this.wrapTime(this.юР - this.юс);
            int var4 = this.wrapTime(this.юм - this.юР);
            int var5 = this.wrapTime(this.юМ - this.юм);
            int var6 = var2 + var3 + var4 + var5;
            if (var6 != 24000) {
               Config.warn("Invalid fadeIn/fadeOut times, sum is not 24h: " + var6);
               return false;
            } else if (this.юу < 0.0F) {
               Config.warn("Invalid speed: " + this.юу);
               return false;
            } else if (this.ю必 <= 0) {
               Config.warn("Invalid daysLoop: " + this.ю必);
               return false;
            } else {
               return true;
            }
         } else {
            Config.warn("Invalid times, required are: startFadeIn, endFadeIn and endFadeOut.");
            return false;
         }
      }
   }

   public CustomSkyLayer(Properties var1, String var2) {
      this.х = null;
      this.юМ = -1;
      this.юс = -1;
      this.юР = -1;
      this.юм = -1;
      this.юл = 1;
      this.юх = false;
      this.юу = 1.0F;
      this.Ц = в;
      this.й = null;
      this.ю必 = 8;
      this.ю2 = true;
      this.юи = false;
      this.юЧ = false;
      this.й = null;
      this.Ъ = null;
      this.ю西 = 1.0F;
      this.й = null;
      this.юЕ = -1;
      this.й = null;
      PropertyValueParser var3 = new PropertyValueParser("CustomSky");
      this.х = var1.getProperty("source", var2);
      this.юМ = this.method9546(var1.getProperty("startFadeIn"));
      this.юс = this.method9546(var1.getProperty("endFadeIn"));
      this.юР = this.method9546(var1.getProperty("startFadeOut"));
      this.юм = this.method9546(var1.getProperty("endFadeOut"));
      this.юл = у6.Ю(var1.getProperty("blend"));
      this.юх = this.parseBoolean(var1.getProperty("rotate"), true);
      this.юу = this.parseFloat(var1.getProperty("speed"), 1.0F);
      this.Ц = this.parseAxis(var1.getProperty("axis"), в);
      this.й = var3.parseIntRangeSet(var1.getProperty("days"));
      this.ю必 = var3.parseIntDefault(var1.getProperty("daysLoop"), 8);
      List var4 = this.parseWeatherList(var1.getProperty("weather", "clear"));
      this.ю2 = var4.contains("clear");
      this.юи = var4.contains("rain");
      this.юЧ = var4.contains("thunder");
      this.й = var3.parseBiomeArray(var1.getProperty("biomes"));
      this.Ъ = var3.parseIntRangeSet(var1.getProperty("heights"));
      this.ю西 = this.parseFloat(var1.getProperty("transition"), 1.0F);
   }

   private float calcWeatherBlend(float var1, float var2) {
      float var3 = 1.0F - var1;
      float var4 = var1 - var2;
      float var5 = 0.0F;
      if (this.ю2) {
         var5 += var3;
      }

      if (this.юи) {
         var5 += var4;
      }

      if (this.юЧ) {
         var5 += var2;
      }

      return ля.х(var5, 0.0F, 1.0F);
   }

   private float calcBiomeHeightFactor(Вг var1) {
      if (this.й == null && this.Ъ == null) {
         return 1.0F;
      } else {
         float var2 = this.getBiomeHeightWeight(var1);
         if (this.й == null) {
            this.й = new lщ(var2, this.ю西);
         }

         return this.й.诶(var2);
      }
   }

   @Override
   public String toString() {
      return this.х + ", " + this.юМ + "-" + this.юс + " " + this.юР + "-" + this.юм;
   }

   public void render(Вг var1, MatrixStack var2, int var3, float var4, float var5, float var6) {
      float var7 = this.calcBiomeHeightFactor(var1);
      float var8 = this.calcWeatherBlend(var5, var6);
      float var9 = this.calcTimeFade(var3);
      float var10 = var7 * var8 * var9;
      var10 = Config.clampFloat(var10, 0.0F, 1.0F);
      if (!(var10 < 1.0E-4F)) {
         GlStateManager.setActiveTexture(this.юЕ);
         у6.Й(this.юл, var10);
         GlStateManager.pushMatrix();
         GlStateManager.mulMatrix(var2.peek().getKey());
         if (this.юх) {
            float var11 = 0.0F;
            if (this.юу != (float)Math.round(this.юу)) {
               long var12 = (var1.getDayTime() + 18000L) / 24000L;
               double var14 = (double)(this.юу % 1.0F);
               double var16 = (double)var12 * var14;
               var11 = (float)(var16 % 1.0);
            }

            GlStateManager.rotatef(360.0F * (var11 + var4 * this.юу), this.Ц[0], this.Ц[1], this.Ц[2]);
         }

         Я3 var19 = Я3.getInstance();
         GlStateManager.rotatef(90.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotatef(-90.0F, 0.0F, 0.0F, 1.0F);
         this.renderFace(var19, 4);
         GlStateManager.pushMatrix();
         GlStateManager.rotatef(90.0F, 1.0F, 0.0F, 0.0F);
         this.renderFace(var19, 1);
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.rotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         this.renderFace(var19, 0);
         GlStateManager.popMatrix();
         GlStateManager.rotatef(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderFace(var19, 5);
         GlStateManager.rotatef(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderFace(var19, 2);
         GlStateManager.rotatef(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderFace(var19, 3);
         GlStateManager.popMatrix();
      }
   }

   public boolean isActiveForTime(Вг var1, int var2) {
      if (var1 != this.й) {
         this.й = var1;
         this.й = null;
      }

      if (this.isTimeInRange(var2, this.юм, this.юМ)) {
         return false;
      } else {
         if (this.й != null) {
            long var3 = var1.getDayTime();
            long var5 = var3 - (long)this.юМ;

            while (var5 < 0L) {
               var5 += (long)(24000 * this.ю必);
            }

            int var7 = (int)(var5 / 24000L);
            int var8 = var7 % this.ю必;
            if (!this.й.В(var8)) {
               return false;
            }
         }

         return true;
      }
   }

   private float calcTimeFade(int var1) {
      if (this.isTimeInRange(var1, this.юМ, this.юс)) {
         int var4 = this.wrapTime(this.юс - this.юМ);
         int var5 = this.wrapTime(var1 - this.юМ);
         return (float)var5 / (float)var4;
      } else if (this.isTimeInRange(var1, this.юс, this.юР)) {
         return 1.0F;
      } else if (this.isTimeInRange(var1, this.юР, this.юм)) {
         int var2 = this.wrapTime(this.юм - this.юР);
         int var3 = this.wrapTime(var1 - this.юР);
         return 1.0F - (float)var3 / (float)var2;
      } else {
         return 0.0F;
      }
   }

   private List parseWeatherList(String var1) {
      List var2 = Arrays.asList("clear", "rain", "thunder");
      ArrayList var3 = new ArrayList();
      String[] var4 = Config.tokenize(var1, " ");

      for (int var5 = 0; var5 < var4.length; var5++) {
         String var6 = var4[var5];
         if (!var2.contains(var6)) {
            Config.warn("Unknown weather: " + var6);
         } else {
            var3.add(var6);
         }
      }

      return var3;
   }

   private float[] parseAxis(String var1, float[] var2) {
      if (var1 == null) {
         return var2;
      } else {
         String[] var3 = Config.tokenize(var1, " ");
         if (var3.length != 3) {
            Config.warn("Invalid axis: " + var1);
            return var2;
         } else {
            float[] var4 = new float[3];

            for (int var5 = 0; var5 < var3.length; var5++) {
               var4[var5] = Config.parseFloat(var3[var5], Float.MIN_VALUE);
               if (var4[var5] == Float.MIN_VALUE) {
                  Config.warn("Invalid axis: " + var1);
                  return var2;
               }
            }

            float var8 = var4[0];
            float var6 = var4[1];
            float var7 = var4[2];
            if (var8 * var8 + var6 * var6 + var7 * var7 < 1.0E-5F) {
               Config.warn("Invalid axis values: " + var1);
               return var2;
            } else {
               return new float[]{var7, var6, -var8};
            }
         }
      }
   }

   private int method9546(String var1) {
      if (var1 == null) {
         return -1;
      } else {
         String[] var2 = Config.tokenize(var1, ":");
         if (var2.length != 2) {
            Config.warn("Invalid time: " + var1);
            return -1;
         } else {
            String var3 = var2[0];
            String var4 = var2[1];
            int var5 = Config.parseInt(var3, -1);
            int var6 = Config.parseInt(var4, -1);
            if (var5 >= 0 && var5 <= 23 && var6 >= 0 && var6 <= 59) {
               var5 -= 6;
               if (var5 < 0) {
                  var5 += 24;
               }

               return var5 * 1000 + (int)((double)var6 / 60.0 * 1000.0);
            } else {
               Config.warn("Invalid time: " + var1);
               return -1;
            }
         }
      }
   }

   private float parseFloat(String var1, float var2) {
      if (var1 == null) {
         return var2;
      } else {
         float var3 = Config.parseFloat(var1, Float.MIN_VALUE);
         if (var3 == Float.MIN_VALUE) {
            Config.warn("Invalid value: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   public static void initDefaultAxis() {
      в = new float[]{1.0F, 0.0F, 0.0F};
   }

   private int wrapTime(int var1) {
      while (var1 >= 24000) {
         var1 -= 24000;
      }

      while (var1 < 0) {
         var1 += 24000;
      }

      return var1;
   }

   private void renderFace(Я3 var1, int var2) {
      ЖБ var3 = var1.getBuffer();
      float var4 = (float)(var2 % 3) / 3.0F;
      float var5 = (float)(var2 / 3) / 2.0F;
      var3.begin(7, лМ.POSITION_TEX);
      var3.pos(-100.0, -100.0, -100.0).tex(var4, var5).endVertex();
      var3.pos(-100.0, -100.0, 100.0).tex(var4, var5 + 0.5F).endVertex();
      var3.pos(100.0, -100.0, 100.0).tex(var4 + 0.33333334F, var5 + 0.5F).endVertex();
      var3.pos(100.0, -100.0, -100.0).tex(var4 + 0.33333334F, var5).endVertex();
      var1.draw();
   }

   private boolean parseBoolean(String var1, boolean var2) {
      if (var1 == null) {
         return var2;
      } else if (var1.toLowerCase().equals("true")) {
         return true;
      } else if (var1.toLowerCase().equals("false")) {
         return false;
      } else {
         Config.warn("Unknown boolean: " + var1);
         return var2;
      }
   }

   private float getBiomeHeightWeight(Вг var1) {
      ЪЮ var2 = 西ж.getInstance().getRenderViewEntity();
      if (var2 == null) {
         return 0.0F;
      } else {
         цМ var3 = var2.getPosition();
         if (this.й != null) {
            1У var4 = var1.getBiome(var3);
            if (var4 == null) {
               return 0.0F;
            }

            if (!ShaderRenderFilter.matchesEntityTypeArray(var4, this.й)) {
               return 0.0F;
            }
         }

         return this.Ъ != null && !this.Ъ.В(var3.getY()) ? 0.0F : 1.0F;
      }
   }

   private boolean isTimeInRange(int var1, int var2, int var3) {
      return var2 <= var3 ? var1 >= var2 && var1 <= var3 : var1 >= var2 || var1 <= var3;
   }
}
