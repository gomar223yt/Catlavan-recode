package catlavan.font;

import S5iauy.Xe8;
import catlavan.render.GlStateManager;
import catlavan.render.MatrixStack;
import catlavan.util.ColorUtil3;
import java.awt.Color;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL11;
import sg.Ф8;
import sg.щЖ;

public final class FontDrawUtil implements Supplier {
   double verticalCenterOffset;
   static double verticalCenterOffsetAlt = 3.0;
   static String colorCodeCharsA = "0123456789abcdefklmnor";
   static String colorCodeCharsB = "0123456789abcdefklmnor";
   static int[] colorTable;
   static float colorScaleR = 255.0F;
   static float colorScaleG = 255.0F;
   static float colorScaleB = 255.0F;
   String colorCodeCharsC;
   String colorCodeCharsD;
   float colorScaleR2;
   float colorScaleG2;
   float colorScaleB2;
   float componentScaleR;
   float componentScaleG;
   float componentScaleB;
   double yOffset;
   String colorCodeCharsE;
   String colorCodeCharsF;
   float colorScaleR3;
   float colorScaleG3;
   float colorScaleB3;
   int colorMaskHigh;
   int colorMaskLow;
   double yOffsetAlt;
   static float roundingFactor = 0.5F;
   static double shadowYOffset = 3.0;
   String colorCodeCharsG;
   String colorCodeCharsH;
   float colorScaleR4;
   float colorScaleG4;
   float colorScaleB4;

   public static float drawCenteredYString(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7) {
      return drawStringRaw(var0, var1, var2, var3, var5 + (double)(var1.getTotalHeight() / 2.0F) + verticalCenterOffset, false, var7);
   }

   public static float drawCenteredXString(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7) {
      return drawStringRaw(var0, var1, var2, var3 - (double)(var1.measureStringWidth(var2) / 2.0F), var5, false, var7);
   }

   private static float drawTextComponent(MatrixStack var0, CustomFontRenderer var1, щЖ var2, double var3, double var5, boolean var7, int var8) {
      var5 -= verticalCenterOffsetAlt;
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      float var9 = var1.getScaledHeight();
      float var10 = snapCoord(var3) / var9;
      float var11 = var10;
      float var12 = snapCoord(var5) / var9;
      float var13 = 1.0F;
      float var14 = 1.0F;
      float var15 = 1.0F;
      float var16 = 1.0F;
      boolean var17 = false;
      boolean var18 = false;
      GlStateManager.disableStencilTest();
      GlStateManager.blendFunc(770, 771);
      var0.push();
      var0.scale(var9, var9, 1.0F);
      var1.beginRender();
      Ф8 var19 = var0.peek().getKey();

      for (int var20 = 0; var20 < var2.getString().length(); var20++) {
         if (var20 >= var2.getSiblings().size()) {
            char var21 = var2.getString().charAt(var20);
            if (var21 == 167 && var20 + 1 < var2.getString().length() && colorCodeCharsA.indexOf(var2.getString().toLowerCase().charAt(var20 + 1)) != -1) {
               int var22 = colorCodeCharsB.indexOf(var2.getString().toLowerCase().charAt(var20 + 1));
               if (var22 < 16) {
                  if (var7) {
                     var22 += 16;
                  }

                  int var23 = colorTable[var22];
                  var13 = (float)(var23 >> 16 & 0xFF) / colorScaleR;
                  var14 = (float)(var23 >> 8 & 0xFF) / colorScaleG;
                  var15 = (float)(var23 & 0xFF) / colorScaleB;
               }

               var20++;
            } else {
               var11 += var1.renderChar(var19, var21, var11, var12, false, false, var13, var14, var15, var16);
            }
         } else {
            щЖ var27 = (щЖ)var2.getSiblings().get(var20);
            if (var27.getString().isEmpty()) {
               char var28 = var2.getString().charAt(var20);
               if (var28 == 167 && var20 + 1 < var2.getString().length() && colorCodeCharsC.indexOf(var2.getString().toLowerCase().charAt(var20 + 1)) != -1) {
                  int var30 = colorCodeCharsD.indexOf(var2.getString().toLowerCase().charAt(var20 + 1));
                  if (var30 < 16) {
                     if (var7) {
                        var30 += 16;
                     }

                     int var24 = colorTable[var30];
                     var13 = (float)(var24 >> 16 & 0xFF) / colorScaleR2;
                     var14 = (float)(var24 >> 8 & 0xFF) / colorScaleG2;
                     var15 = (float)(var24 & 0xFF) / colorScaleB2;
                  }

                  var20++;
               } else {
                  var11 += var1.renderChar(var19, var28, var11, var12, false, false, var13, var14, var15, var16);
               }
            } else {
               char var29 = var27.getString().charAt(0);
               if (var27.getStyle().getColor() != null) {
                  int var31 = var27.getStyle().getColor().getColor();
                  var13 = (float)(var31 >> 16 & 0xFF) / componentScaleR;
                  var14 = (float)(var31 >> 8 & 0xFF) / componentScaleG;
                  var15 = (float)(var31 & 0xFF) / componentScaleB;
               }

               float var32 = var1.renderChar(var19, var29, var11, var12, var17, var18, var13, var14, var15, var16);
               var11 += var32;
            }
         }
      }

      var1.endRender();
      var0.pop();
      GlStateManager.enableBlend();
      return (var11 - var10) * var9;
   }

   public static void buildColorTable() {
      colorTable = new int[32];

      for (int var0 = 0; var0 < 32; var0++) {
         int var1 = (var0 >> 3 & 1) * 85;
         int var2 = (var0 >> 2 & 1) * 170 + var1;
         int var3 = (var0 >> 1 & 1) * 170 + var1;
         int var4 = (var0 & 1) * 170 + var1;
         if (var0 == 6) {
            var2 += 85;
         }

         if (var0 >= 16) {
            var2 /= 4;
            var3 /= 4;
            var4 /= 4;
         }

         colorTable[var0] = (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
      }
   }

   public static float drawComponentCenteredX(MatrixStack var0, CustomFontRenderer var1, щЖ var2, double var3, double var5, int var7) {
      return drawComponentWithShadow(var0, var1, var2, var3, var5, var7, getShadowColor(var7));
   }

   public static void drawComponentCenteredXVoid(MatrixStack var0, CustomFontRenderer var1, щЖ var2, double var3, double var5, int var7) {
      drawTextComponent(var0, var1, var2, var3 - (double)(var1.measureStringWidth(var2.getString()) / 2.0F), var5, false, var7);
   }

   public static float drawComponentWithShadow(MatrixStack var0, CustomFontRenderer var1, щЖ var2, double var3, double var5, int var7, int var8) {
      drawTextComponent(var0, var1, var2, var3 + 1.0, var5, true, var8);
      return drawTextComponent(var0, var1, var2, var3, var5 - 1.0, false, var7) + 1.0F;
   }

   public static float drawString(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7) {
      return drawStringRaw(var0, var1, var2, var3, var5, false, var7);
   }

   public static void drawStringVoid(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7) {
      drawStringRaw(var0, var1, var2, var3 - (double)(var1.measureStringWidth(var2) / 2.0F), var5, false, var7);
   }

   public static float drawComponentRaw(MatrixStack var0, CustomFontRenderer var1, щЖ var2, double var3, double var5, boolean var7, int var8) {
      var5 -= yOffset;
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      float var9 = var1.getScaledHeight();
      float var10 = snapCoord(var3) / var9;
      float var11 = var10;
      float var12 = snapCoord(var5) / var9;
      float[] var13 = ColorUtil3.toFloatArray(var8);
      GlStateManager.disableStencilTest();
      GlStateManager.blendFunc(770, 771);
      var0.push();
      var0.scale(var9, var9, 1.0F);
      var1.beginRender();
      Ф8 var14 = var0.peek().getKey();
      float var15 = 1.0F;
      float var16 = 1.0F;
      float var17 = 1.0F;

      for (щЖ var19 : var2.getSiblings()) {
         if (var19.getSiblings().isEmpty()) {
            String var20 = !((щЖ)var2.getSiblings().get(0)).getString().isEmpty() ? Xe8.Щ<"makeConcatWithConstants">(var19.getString()) : var19.getString();
            int var21 = var20.length();
            String var22 = var20.toLowerCase();

            for (int var23 = 0; var23 < var21; var23++) {
               char var24 = var20.charAt(var23);
               if (var24 == 167 && var23 + 1 < var21 && colorCodeCharsE.indexOf(var22.charAt(var23 + 1)) != -1) {
                  int var25 = colorCodeCharsF.indexOf(var22.charAt(var23 + 1));
                  if (var25 < 16) {
                     if (var7) {
                        var25 += 16;
                     }

                     int var26 = colorTable[var25];
                     var15 = (float)(var26 >> 16 & 0xFF) / colorScaleR3;
                     var16 = (float)(var26 >> 8 & 0xFF) / colorScaleG3;
                     var17 = (float)(var26 & 0xFF) / colorScaleB3;
                  }

                  var23++;
               } else {
                  System.out.println("" + var15 + var16 + var17);
                  var11 += var1.renderChar(var14, var24, var11, var12, false, false, var15, var16, var17, 1.0F);
               }
            }
         }

         for (щЖ var31 : var19.getSiblings()) {
            if (!var31.getString().isEmpty()) {
               char var32 = var31.getString().charAt(0);
               float var33 = 1.0F;
               float var34 = 1.0F;
               float var35 = 1.0F;
               float var36 = 1.0F;
               if (var31.getStyle().getColor() != null) {
                  var13 = ColorUtil3.toFloatArray(var31.getStyle().getColor().getColor());
                  var33 = var13[0];
                  var34 = var13[1];
                  var35 = var13[2];
                  var36 = 1.0F;
               }

               var11 += var1.renderChar(var14, var32, var11, var12, false, false, var33, var34, var35, var36);
            }
         }
      }

      var1.endRender();
      var0.pop();
      GlStateManager.enableBlend();
      return (var11 - var10) * var9;
   }

   public static float drawComponentLeft(MatrixStack var0, CustomFontRenderer var1, щЖ var2, double var3, double var5, int var7) {
      return drawTextComponent(var0, var1, var2, var3, var5, false, var7);
   }

   private static float drawStringWithShadow(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7, int var8) {
      drawStringRaw(var0, var1, var2, var3 + 1.0, var5, true, var8);
      return drawStringRaw(var0, var1, var2, var3, var5 - 1.0, false, var7) + 1.0F;
   }

   public static int getShadowColor(int var0) {
      return new Color((var0 & colorMaskHigh) >> 2 | var0 & colorMaskLow).getRGB();
   }

   public static float drawStringWithShadowAlt(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7) {
      return drawStringWithShadow(var0, var1, var2, var3, var5, var7, getShadowColor(var7));
   }

   public static float drawCenteredBothString(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, int var7) {
      return drawStringRaw(
         var0, var1, var2, var3 - (double)(var1.measureStringWidth(var2) / 2.0F), var5 + (double)(var1.getTotalHeight() / 2.0F) + yOffsetAlt, false, var7
      );
   }

   private static float snapCoord(double var0) {
      return (float)Math.round((float)var0 * 2.0F) * roundingFactor;
   }

   private static float drawStringRaw(MatrixStack var0, CustomFontRenderer var1, String var2, double var3, double var5, boolean var7, int var8) {
      var5 -= shadowYOffset;
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      float var9 = var1.getScaledHeight();
      float var10 = snapCoord(var3) / var9;
      float var11 = var10;
      float var12 = snapCoord(var5) / var9;
      float[] var13 = ColorUtil3.toFloatArray(var8);
      float var14 = var13[0];
      float var15 = var13[1];
      float var16 = var13[2];
      float var17 = var13[3];
      GlStateManager.disableStencilTest();
      GlStateManager.blendFunc(770, 771);
      var0.push();
      var0.scale(var9, var9, 1.0F);
      var1.beginRender();
      Ф8 var18 = var0.peek().getKey();
      int var19 = var2.length();
      String var20 = var2.toLowerCase();

      for (int var21 = 0; var21 < var19; var21++) {
         char var22 = var2.charAt(var21);
         if (var22 == 167 && var21 + 1 < var19 && colorCodeCharsG.indexOf(var20.charAt(var21 + 1)) != -1) {
            int var23 = colorCodeCharsH.indexOf(var20.charAt(var21 + 1));
            if (var23 < 16) {
               if (var7) {
                  var23 += 16;
               }

               int var24 = colorTable[var23];
               var14 = (float)(var24 >> 16 & 0xFF) / colorScaleR4;
               var15 = (float)(var24 >> 8 & 0xFF) / colorScaleG4;
               var16 = (float)(var24 & 0xFF) / colorScaleB4;
            }

            var21++;
         } else {
            var11 += var1.renderChar(var18, var22, var11, var12, false, false, var14, var15, var16, var17);
         }
      }

      var1.endRender();
      var0.pop();
      GlStateManager.enableBlend();
      return (var11 - var10) * var9;
   }

   static {
      Ч8 = " \u0001";
      Ч2 = "\u0001 \u0001 \u0001";
   }
}
