package catlavan.util;

import catlavan.render.RenderSystem;
import java.awt.Color;
import sg.УХ;

public class ColorUtil implements McContextHolder {
   float maxColorF;
   float maxColorF2;
   float maxColorF3;
   double hueRangeFull;
   float hueRangeFullF;
   float hueDivisorF;
   double hueHalfD;
   float negHueDivisorF;
   float posHueDivisorF;
   float alphaScaleF;
   static float brightnessScaleR = 255.0F;
   static float brightnessScaleG = 255.0F;
   static float brightnessScaleB = 255.0F;
   static float alphaScaleDivisor = 255.0F;
   static int defaultColor = -4741900;
   String hexPrefix;
   int opaqueBlack;
   int opaqueBlack2;
   int opaqueBlack3;
   float hsvConvScale;
   float hsvConvOffset;
   int hsvConvAlphaMask;
   float hsvSectorScale;
   float hsvChannel0Scale;
   float hsvChannel0Offset;
   float hsvChannel1Scale;
   float hsvChannel1Offset;
   float hsvChannel2Scale;
   float hsvChannel2Offset;
   float hsvSector1Scale;
   float hsvSector1Offset;
   float hsvSector1ScaleG;
   float hsvSector1OffsetG;
   float hsvSector1ScaleB;
   float hsvSector1OffsetB;
   float hsvSector2ScaleR;
   float hsvSector2OffsetR;
   float hsvSector2ScaleG;
   float hsvSector2OffsetG;
   float hsvSector2ScaleB;
   float hsvSector2OffsetB;
   float hsvSector3ScaleR;
   float hsvSector3OffsetR;
   float hsvSector3ScaleG;
   float hsvSector3OffsetG;
   float hsvSector3ScaleB;
   float hsvSector3OffsetB;
   float hsvSector4ScaleR;
   float hsvSector4OffsetR;
   float hsvSector4ScaleG;
   float hsvSector4OffsetG;
   float hsvSector4ScaleB;
   float hsvSector4OffsetB;
   float hsvSector5ScaleR;
   float hsvSector5OffsetR;
   float hsvSector5ScaleG;
   float hsvSector5OffsetG;
   float hsvSector5ScaleB;
   float hsvSector5OffsetB;
   String invalidHueError;
   int hsvAlphaMask;
   static float redDivisor = 255.0F;
   static float greenDivisor = 255.0F;
   static float blueDivisor = 255.0F;
   long rainbowPeriod;
   float rainbowColorCount;
   float rainbowLerpDivisor;
   float alphaScaleDivisor2;
   static float floatArrayRedDiv = 255.0F;
   static float floatArrayGreenDiv = 255.0F;
   static float floatArrayBlueDiv = 255.0F;
   int colorPurple;
   int colorGreen;
   int colorYellow;
   int colorOrange;
   static float rgbaRedDiv = 255.0F;
   static float rgbaGreenDiv = 255.0F;
   float rgbaBlueDiv;
   float rgbaAlphaDiv;
   float floatArrayAlphaDiv;
   float brightnessAlphaDivisor;
   static int alphaStripMask = 16777215;
   long hueCyclePeriod;
   static int rgbMask = 16777215;

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static void glColorFromInt(int var0, float var1) {
      float var2 = (float)(var0 >> 16 & 0xFF) / maxColorF;
      float var3 = (float)(var0 >> 8 & 0xFF) / maxColorF2;
      float var4 = (float)(var0 & 0xFF) / maxColorF3;
      RenderSystem.clearColor(var2, var3, var4, var1);
   }

   public static int hueShiftColor(int var0, int var1, float var2, float var3, float var4) {
      float var5 = (float)packWithAlpha(var0, var1);
      var5 = (float)((double)var5 % hueRangeFull);
      float var6;
      return method6692(
         Color.HSBtoRGB((double)((var6 = var5 % hueRangeFullF) / hueDivisorF) < hueHalfD ? -(var6 / negHueDivisorF) : var6 / posHueDivisorF, var2, var3),
         Math.max(0, Math.min(255, (int)(var4 * alphaScaleF)))
      );
   }

   public static float[] toRgbaFloatArray(int var0) {
      return new float[]{getRedRaw(var0), getGreenF(var0), getBlueF(var0), getAlphaF(var0)};
   }

   public static int adjustBrightness(int var0, float var1) {
      float[] var2 = method1537(var0);
      float[] var3 = Color.RGBtoHSB((int)(var2[0] * brightnessScaleR), (int)(var2[1] * brightnessScaleG), (int)(var2[2] * brightnessScaleB), null);
      var3[2] *= var1;
      var3[2] = Math.max(0.0F, Math.min(1.0F, var3[2]));
      int var4 = Color.HSBtoRGB(var3[0], var3[1], var3[2]);
      return method4988(var4, (float)((int)(var2[3] * alphaScaleDivisor)));
   }

   public static void setDefaultColor(int var0) {
      defaultColor = setAlpha(var0, 255);
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }

   public static int getDefaultColor(float var0) {
      return defaultColor;
   }

   public static int parseHexColor(String var0) {
      if (var0 != null && var0.length() == 7 && var0.startsWith(hexPrefix)) {
         int var1 = Integer.parseInt(var0.substring(1), 16);
         return opaqueBlack2 | var1;
      } else {
         return opaqueBlack;
      }
   }

   public static int method5986(float var0, float var1, float var2) {
      if (var1 == 0.0F) {
         int var11 = (int)(var2 * hsvConvScale + hsvConvOffset);
         return hsvConvAlphaMask | var11 << 16 | var11 << 8 | var11;
      } else {
         float var6 = (var0 - (float)Math.floor((double)var0)) * hsvSectorScale;
         float var7 = var6 - (float)Math.floor((double)var6);
         float var8 = var2 * (1.0F - var1);
         float var9 = var2 * (1.0F - var1 * var7);
         float var10 = var2 * (1.0F - var1 * (1.0F - var7));
         int var3;
         int var4;
         int var5;
         switch ((int)var6) {
            case 0:
               var3 = (int)(var2 * hsvChannel0Scale + hsvChannel0Offset);
               var4 = (int)(var10 * hsvChannel1Scale + hsvChannel1Offset);
               var5 = (int)(var8 * hsvChannel2Scale + hsvChannel2Offset);
               break;
            case 1:
               var3 = (int)(var9 * hsvSector1Scale + hsvSector1Offset);
               var4 = (int)(var2 * hsvSector1ScaleG + hsvSector1OffsetG);
               var5 = (int)(var8 * hsvSector1ScaleB + hsvSector1OffsetB);
               break;
            case 2:
               var3 = (int)(var8 * hsvSector2ScaleR + hsvSector2OffsetR);
               var4 = (int)(var2 * hsvSector2ScaleG + hsvSector2OffsetG);
               var5 = (int)(var10 * hsvSector2ScaleB + hsvSector2OffsetB);
               break;
            case 3:
               var3 = (int)(var8 * hsvSector3ScaleR + hsvSector3OffsetR);
               var4 = (int)(var9 * hsvSector3ScaleG + hsvSector3OffsetG);
               var5 = (int)(var2 * hsvSector3ScaleB + hsvSector3OffsetB);
               break;
            case 4:
               var3 = (int)(var10 * hsvSector4ScaleR + hsvSector4OffsetR);
               var4 = (int)(var8 * hsvSector4ScaleG + hsvSector4OffsetG);
               var5 = (int)(var2 * hsvSector4ScaleB + hsvSector4OffsetB);
               break;
            case 5:
               var3 = (int)(var2 * hsvSector5ScaleR + hsvSector5OffsetR);
               var4 = (int)(var8 * hsvSector5ScaleG + hsvSector5OffsetG);
               var5 = (int)(var9 * hsvSector5ScaleB + hsvSector5OffsetB);
               break;
            default:
               throw new IllegalArgumentException(invalidHueError);
         }

         return hsvAlphaMask | var3 << 16 | var4 << 8 | var5;
      }
   }

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static float getAlphaF(int var0) {
      return (float)getAlphaChannel(var0) / redDivisor;
   }

   public static int method4988(int var0, float var1) {
      return packRGBAFromDoubles(
         (double)getRedChannel(var0), (double)getGreenChannel(var0), (double)getBlueRaw(var0), (double)((float)method6482(var0) * var1 / greenDivisor)
      );
   }

   public static int adjustAlpha(int var0, float var1) {
      return packRGBA(getRed(var0), getGreen(var0), getBlue(var0), Math.round((float)getAlphaChannel(var0) * var1));
   }

   public static Double lerpDouble(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static float getGreenF(int var0) {
      return (float)getGreen(var0) / blueDivisor;
   }

   public static int rainbowColor(int var0, int var1, int... var2) {
      int var3 = (int)((System.currentTimeMillis() / (long)var0 + (long)var1) % rainbowPeriod);
      var3 = (var3 > 180 ? 360 - var3 : var3) + 180;
      int var4 = (int)((float)var3 / rainbowColorCount * (float)var2.length);
      if (var4 == var2.length) {
         var4--;
      }

      int var5 = var2[var4];
      int var6 = var2[var4 == var2.length - 1 ? 0 : var4 + 1];
      return lerpColorsF(var5, var6, (float)var3 / rainbowLerpDivisor * (float)var2.length - (float)var4);
   }

   public static int getBlueRaw(int var0) {
      return var0 & 0xFF;
   }

   public static void initDefaultColor(int var0) {
      glColorFromInt(var0, (float)(var0 >> 24 & 0xFF) / alphaScaleDivisor2);
   }

   public static float[] method1537(int var0) {
      return new float[]{
         (float)getRed(var0) / floatArrayRedDiv, (float)getGreen(var0) / floatArrayGreenDiv, (float)getBlue(var0) / floatArrayBlueDiv, getAlphaF(var0)
      };
   }

   public static void initPresetColors() {
      defaultColor = method5926(183, 164, 244, 255);
      colorPurple = method5926(36, 218, 118, 255);
      colorGreen = method5926(255, 196, 67, 255);
      colorYellow = method5926(255, 134, 0, 255);
      colorOrange = method5926(239, 72, 54, 255);
   }

   public static float getBlueF(int var0) {
      return (float)getBlue(var0) / rgbaRedDiv;
   }

   public static int method5926(int var0, int var1, int var2, int var3) {
      return var3 << 24 | var0 << 16 | var1 << 8 | var2;
   }

   public static float getRedRaw(int var0) {
      return (float)getRed(var0) / rgbaGreenDiv;
   }

   public static int packRGBA(int var0, int var1, int var2, int var3) {
      int var4 = 0;
      var4 |= var3 << 24;
      var4 |= var0 << 16;
      var4 |= var1 << 8;
      int var8;
      return var8 = var4 | var2;
   }

   public static float[] toRgbaArray(int var0) {
      return new float[]{
         (float)(var0 >> 16 & 0xFF) / rgbaBlueDiv,
         (float)(var0 >> 8 & 0xFF) / rgbaAlphaDiv,
         (float)(var0 & 0xFF) / floatArrayAlphaDiv,
         (float)(var0 >> 24 & 0xFF) / brightnessAlphaDivisor
      };
   }

   public static int setAlpha(int var0, int var1) {
      return var0 & alphaStripMask | var1 << 24;
   }

   public static int getRedChannel(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int packRGBAFromDoubles(double var0, double var2, double var4, double var6) {
      return method5926((int)var0, (int)var2, (int)var4, (int)var6);
   }

   public static int lerpColorsF(int var0, int var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      int var3 = getRedChannel(var0);
      int var4 = getGreenChannel(var0);
      int var5 = getBlueRaw(var0);
      int var6 = method6482(var0);
      int var7 = getRedChannel(var1);
      int var8 = getGreenChannel(var1);
      int var9 = getBlueRaw(var1);
      int var10 = method6482(var1);
      int var11 = lerpColorsD(var3, var7, (double)var2);
      int var12 = lerpColorsD(var4, var8, (double)var2);
      int var13 = lerpColorsD(var5, var9, (double)var2);
      int var14 = lerpColorsD(var6, var10, (double)var2);
      return var14 << 24 | var11 << 16 | var12 << 8 | var13;
   }

   public static int lerpColorsD(int var0, int var1, double var2) {
      return lerpDouble((double)var0, (double)var1, (double)((float)var2)).intValue();
   }

   public static int toGrayscale(int var0) {
      return packRGBA(var0, var0, var0, 255);
   }

   public static int getAlphaChannel(int var0) {
      return var0 >> 24 & 0xFF;
   }

   private static int packWithAlpha(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      long var4 = (var2 / (long)var0 + (long)var1) % hueCyclePeriod;
      return (int)var4;
   }

   public static int method6482(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static int method6692(int var0, int var1) {
      return УХ.clamp(var1, 0, 255) << 24 | var0 & rgbMask;
   }

   public static int getGreenChannel(int var0) {
      return var0 >> 8 & 0xFF;
   }
}
