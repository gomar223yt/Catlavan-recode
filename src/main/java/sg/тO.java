package sg;

import catlavan.lib.optifine.Config;
import catlavan.module.render.AntiEffectsModule;
import catlavan.render.CustomColors;
import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import catlavan.render.ShadersRender;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ColorUtil;
import catlavan.util.ColorUtil3;
import catlavan.util.McContextHolder;
import catlavan.util.Reflector;
import java.util.function.Supplier;

public class тO implements Supplier {
   int lastWaterFogColor;
   int waterFogColor;
   static long waterFogUpdateTime = -1L;
   static boolean fogStandard = true;
   static float red = 0.7176471F;
   static float green = 0.6431373F;
   static float blue = 0.95686275F;

   public static void бх() {
      lastWaterFogColor = -1;
      waterFogColor = -1;
      waterFogUpdateTime = -1L;
      fogStandard = false;
   }

   public static void applyFog() {
      RenderSystem.uniform4fv(2918, red, green, blue, 1.0F);
      if (Config.isShaders()) {
         ShadersRender.setFogColorRgb(red, green, blue);
      }
   }

   public static void setupFog(П诶 var0, СЧ var1, float var2, boolean var3, float var4) {
      fogStandard = false;
      Сй var5 = var0.getFluidState();
      ЪЮ var6 = var0.getRenderViewEntity();
      float var7 = -1.0F;
      if (Reflector.forgeHooksClientFillNormal.3ч()) {
         var7 = Reflector.invokeStaticFloat(Reflector.forgeHooksClientFillNormal, var1, var0, var4, 0.1F);
      }

      if (var7 >= 0.0F) {
         GlStateManager.fogStart(var7);
      } else if (var5.isTagged(оI.WATER)) {
         float var8 = 1.0F;
         var8 = 0.05F;
         if (var6 instanceof п7) {
            п7 var9 = (п7)var6;
            var8 -= var9.getWaterBrightness() * var9.getWaterBrightness() * 0.03F;
            1У var10 = var9.world.getBiome(var9.getPosition());
            if (var10.getCategory() == 1У$ы.SWAMP) {
               var8 += 0.005F;
            }
         }

         RenderSystem.shaderFogShape(var8);
         RenderSystem.bindVertexArray(ЧЙ.EXP2);
      } else {
         float var13;
         float var14;
         if (var5.isTagged(оI.LAVA)) {
            if (var6 instanceof ск && ((ск)var6).isPotionActive(кЕ.FIRE_RESISTANCE)) {
               var13 = 0.0F;
               var14 = 3.0F;
            } else {
               var13 = 0.25F;
               var14 = 1.0F;
            }
         } else if (var6 instanceof ск && ((ск)var6).isPotionActive(кЕ.BLINDNESS)) {
            int var15 = ((ск)var6).getActivePotionEffect(кЕ.BLINDNESS).getDuration();
            if (AntiEffectsModule.boolSettingsGroup.isCheckedByIndex(5)
               && BiConsumerImpl.й.module62.enabled
               && McContextHolder.mc.player.isPotionActive(кЕ.BLINDNESS)) {
               var15 = 0;
            }

            float var11 = УХ.lerp(Math.min(1.0F, (float)var15 / 20.0F), var2, 5.0F);
            if (var1 == СЧ.FOG_SKY) {
               var13 = 0.0F;
               var14 = var11 * 0.8F;
            } else {
               var13 = var11 * 0.25F;
               var14 = var11;
            }
         } else if (var3) {
            fogStandard = true;
            var13 = var2 * 0.05F;
            var14 = Math.min(var2, 192.0F) * 0.5F;
         } else if (var1 == СЧ.FOG_SKY) {
            fogStandard = true;
            var13 = 0.0F;
            var14 = var2;
         } else {
            fogStandard = true;
            var13 = var2 * Config.getFogStart();
            var14 = var2;
         }

         RenderSystem.shaderFogEnd(var13);
         RenderSystem.shaderFogStart(var14);
         RenderSystem.bindVertexArray(ЧЙ.LINEAR);
         RenderSystem.pollEvents();
         if (Reflector.forgeHooksClientGetFluidSprites.3ч()) {
            Reflector.invokeStaticVoid(Reflector.forgeHooksClientGetFluidSprites, var1, var0, var4, var14);
         }
      }
   }

   public static void setupFog(П诶 var0, СЧ var1, float var2, boolean var3) {
      setupFog(var0, var1, var2, var3, 0.0F);
   }

   public static void resetFog() {
      RenderSystem.shaderFogShape(0.0F);
      RenderSystem.bindVertexArray(ЧЙ.EXP2);
   }

   public static void updateFogColor(П诶 var0, float var1, Э诶 var2, int var3, float var4) {
      Сй var5 = var0.getFluidState();
      if (var5.isTagged(оI.WATER)) {
         long var6 = 诶У.milliTime();
         int var8 = var2.getBiome(new цМ(var0.getProjectedView())).getWaterFogColor();
         if (waterFogUpdateTime < 0L) {
            lastWaterFogColor = var8;
            waterFogColor = var8;
            waterFogUpdateTime = var6;
         }

         if (BiConsumerImpl.й.module64.enabled) {
            waterFogColor = ColorUtil.getDefaultColor(0.0F);
            lastWaterFogColor = ColorUtil.getDefaultColor(0.0F);
         }

         int var9 = lastWaterFogColor >> 16 & 0xFF;
         int var10 = lastWaterFogColor >> 8 & 0xFF;
         int var11 = lastWaterFogColor & 0xFF;
         int var12 = waterFogColor >> 16 & 0xFF;
         int var13 = waterFogColor >> 8 & 0xFF;
         int var14 = waterFogColor & 0xFF;
         float var15 = УХ.clamp((float)(var6 - waterFogUpdateTime) / 5000.0F, 0.0F, 1.0F);
         float var16 = УХ.lerp(var15, (float)var12, (float)var9);
         float var17 = УХ.lerp(var15, (float)var13, (float)var10);
         float var18 = УХ.lerp(var15, (float)var14, (float)var11);
         red = var16 / 255.0F;
         green = var17 / 255.0F;
         blue = var18 / 255.0F;
         if (lastWaterFogColor != var8) {
            lastWaterFogColor = var8;
            waterFogColor = УХ.floor(var16) << 16 | УХ.floor(var17) << 8 | УХ.floor(var18);
            waterFogUpdateTime = var6;
         }
      } else if (var5.isTagged(оI.LAVA)) {
         red = 0.6F;
         green = 0.1F;
         blue = 0.0F;
         waterFogUpdateTime = -1L;
      } else {
         float var19 = 0.25F + 0.75F * (float)var3 / 32.0F;
         var19 = 1.0F - (float)Math.pow((double)var19, 0.25);
         Ды var7 = var2.getSkyColor(var0.getBlockPos(), var1);
         var7 = CustomColors.getSkyColorNether(var7, var2, var0.getRenderViewEntity(), var1);
         float var24 = (float)var7.x;
         float var32 = (float)var7.y;
         float var38 = (float)var7.z;
         float var39 = УХ.clamp(УХ.cos(var2.func_242415_f(var1) * (float) (Math.PI * 2)) * 2.0F + 0.5F, 0.0F, 1.0F);
         ют var40 = var2.getBiomeManager();
         Ды var41 = var0.getProjectedView().subtract(2.0, 2.0, 2.0).scale(0.25);
         Ды var42 = кф.func_240807_a_(
            var41, (var3x, var4x, var5x) -> var2.func_239132_a_().func_230494_a_(Ды.unpack(var40.getBiomeAtPosition(var3x, var4x, var5x).getFogColor()), var39)
         );
         var42 = CustomColors.getFogColorOverworld(var42, var2, var0.getRenderViewEntity(), var1);
         red = (float)var42.getX();
         green = (float)var42.getY();
         blue = (float)var42.getZ();
         if (BiConsumerImpl.й.module64.enabled) {
            float[] var44 = ColorUtil3.toFloatArray(ColorUtil.getDefaultColor(0.0F));
            red = var44[0];
            green = var44[1];
            blue = var44[2];
         }

         if (var3 >= 4) {
            float var45 = УХ.sin(var2.getCelestialAngleRadians(var1)) > 0.0F ? -1.0F : 1.0F;
            0с var47 = new 0с(var45, 0.0F, 0.0F);
            float var50 = var0.getViewVector().dot(var47);
            if (var50 < 0.0F) {
               var50 = 0.0F;
            }

            if (var50 > 0.0F) {
               float[] var54 = var2.func_239132_a_().func_230492_a_(var2.func_242415_f(var1), var1);
               if (var54 != null) {
                  var50 *= var54[3];
                  red = red * (1.0F - var50) + var54[0] * var50;
                  green = green * (1.0F - var50) + var54[1] * var50;
                  blue = blue * (1.0F - var50) + var54[2] * var50;
               }
            }
         }

         red = red + (var24 - red) * var19;
         green = green + (var32 - green) * var19;
         blue = blue + (var38 - blue) * var19;
         float var46 = var2.getRainStrength(var1);
         if (var46 > 0.0F) {
            float var48 = 1.0F - var46 * 0.5F;
            float var52 = 1.0F - var46 * 0.4F;
            red *= var48;
            green *= var48;
            blue *= var52;
         }

         float var49 = var2.getThunderStrength(var1);
         if (var49 > 0.0F) {
            float var53 = 1.0F - var49 * 0.5F;
            red *= var53;
            green *= var53;
            blue *= var53;
         }

         waterFogUpdateTime = -1L;
      }

      double var21 = var0.getProjectedView().y * var2.getWorldInfo().getFogDistance();
      if (var0.getRenderViewEntity() instanceof ск && ((ск)var0.getRenderViewEntity()).isPotionActive(кЕ.BLINDNESS)) {
         int var25 = ((ск)var0.getRenderViewEntity()).getActivePotionEffect(кЕ.BLINDNESS).getDuration();
         if (var25 < 20) {
            var21 *= (double)(1.0F - (float)var25 / 20.0F);
         } else {
            var21 = 0.0;
         }
      }

      if (var21 < 1.0 && !var5.isTagged(оI.LAVA)) {
         if (var21 < 0.0) {
            var21 = 0.0;
         }

         var21 *= var21;
         red = (float)((double)red * var21);
         green = (float)((double)green * var21);
         blue = (float)((double)blue * var21);
      }

      if (var4 > 0.0F) {
         red = red * (1.0F - var4) + red * 0.7F * var4;
         green = green * (1.0F - var4) + green * 0.6F * var4;
         blue = blue * (1.0F - var4) + blue * 0.6F * var4;
      }

      if (var5.isTagged(оI.WATER)) {
         float var26 = 0.0F;
         if (var0.getRenderViewEntity() instanceof п7) {
            п7 var33 = (п7)var0.getRenderViewEntity();
            var26 = var33.getWaterBrightness();
         }

         float var34 = Math.min(1.0F / red, Math.min(1.0F / green, 1.0F / blue));
         if (Float.isInfinite(var34)) {
            var34 = Math.nextAfter(var34, 0.0);
         }

         red = red * (1.0F - var26) + red * var34 * var26;
         green = green * (1.0F - var26) + green * var34 * var26;
         blue = blue * (1.0F - var26) + blue * var34 * var26;
      } else if (var0.getRenderViewEntity() instanceof ск && ((ск)var0.getRenderViewEntity()).isPotionActive(кЕ.NIGHT_VISION)) {
         float var27 = Шг.getNightVisionBrightness((ск)var0.getRenderViewEntity(), var1);
         float var35 = Math.min(1.0F / red, Math.min(1.0F / green, 1.0F / blue));
         if (Float.isInfinite(var35)) {
            var35 = Math.nextAfter(var35, 0.0);
         }

         red = red * (1.0F - var27) + red * var35 * var27;
         green = green * (1.0F - var27) + green * var35 * var27;
         blue = blue * (1.0F - var27) + blue * var35 * var27;
      }

      if (var5.isTagged(оI.WATER)) {
         ЪЮ var28 = var0.getRenderViewEntity();
         Ды var36 = CustomColors.getUnderwaterColor(var2, var28.getPosX(), var28.getPosY() + 1.0, var28.getPosZ());
         if (var36 != null) {
            red = (float)var36.x;
            green = (float)var36.y;
            blue = (float)var36.z;
         }
      } else if (var5.isTagged(оI.LAVA)) {
         ЪЮ var29 = var0.getRenderViewEntity();
         Ды var37 = CustomColors.getUnderLavaColor(var2, var29.getPosX(), var29.getPosY() + 1.0, var29.getPosZ());
         if (var37 != null) {
            red = (float)var37.x;
            green = (float)var37.y;
            blue = (float)var37.z;
         }
      }

      if (BiConsumerImpl.й.module64.enabled) {
         float[] var30 = ColorUtil3.toFloatArray(ColorUtil.getDefaultColor(0.0F));
         red = var30[0];
         green = var30[1];
         blue = var30[2];
      }

      if (Reflector.fogColorsEventCtor.exists()) {
         Object var31 = Reflector.newInstance(Reflector.fogColorsEventCtor, var0, var1, red, green, blue);
         Reflector.postForgeEvent(var31);
         red = Reflector.invokeFloat(var31, Reflector.field_Lsg2);
         green = Reflector.invokeFloat(var31, Reflector.fogColorsGetRed);
         blue = Reflector.invokeFloat(var31, Reflector.fogColorsGetGreen);
      }

      ShadersRender.method887(red, green, blue, 0.0F);
      RenderSystem.blendFuncSeparateAlt(red, green, blue, 0.0F);
   }
}
