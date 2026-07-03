package catlavan.util;

import java.util.function.Consumer;
import sg.УХ;
import sg.Ф8;
import sg.цМ;

public class MathUtil2 implements Consumer {
   float[] field_F;

   public static float distanceSquared3f(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var0 - var3;
      float var7 = var1 - var4;
      float var8 = var2 - var5;
      return var6 * var6 + var7 * var7 + var8 * var8;
   }

   public static float roundToFloat(double var0) {
      return (float)((double)Math.round(var0 * 1.0E8) / 1.0E8);
   }

   public static double distanceSquaredFromPos(цМ var0, double var1, double var3, double var5) {
      return distanceSquared3d((double)var0.getX(), (double)var0.getY(), (double)var0.getZ(), var1, var3, var5);
   }

   public static boolean isWithinTolerance(float var0, float var1, float var2) {
      return Math.abs(var0 - var1) <= var2;
   }

   public static int average(int[] var0) {
      if (var0.length <= 0) {
         return 0;
      } else {
         int var1 = sum(var0);
         return var1 / var0.length;
      }
   }

   public static int sum(int[] var0) {
      if (var0.length <= 0) {
         return 0;
      } else {
         int var1 = 0;

         for (int var2 = 0; var2 < var0.length; var2++) {
            int var3 = var0[var2];
            var1 += var3;
         }

         return var1;
      }
   }

   public static float distanceSquaredFromPosF(цМ var0, float var1, float var2, float var3) {
      return distanceSquared3f((float)var0.getX(), (float)var0.getY(), (float)var0.getZ(), var1, var2, var3);
   }

   public static Ф8 getIdentityMatrix() {
      Ф8 var0 = new Ф8();
      var0.setIdentity();
      return var0;
   }

   public static float toDegrees(float var0) {
      return var0 * 180.0F / УХ.PI;
   }

   public static float toRadians(float var0) {
      return var0 / 180.0F * УХ.PI;
   }

   public static int method9716(int var0) {
      int var1 = УХ.smallestEncompassingPowerOfTwo(var0);
      return var0 == var1 ? var1 : var1 / 2;
   }

   public static float fastAsin(float var0) {
      return (float) (Math.PI / 2) - field_F[(int)((double)(var0 + 1.0F) * 32767.5) & 65535];
   }

   public static double distanceSquared3d(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var0 - var6;
      double var14 = var2 - var8;
      double var16 = var4 - var10;
      return var12 * var12 + var14 * var14 + var16 * var16;
   }

   public static float lookupSin(float var0) {
      return field_F[(int)((double)(var0 + 1.0F) * 32767.5) & 65535];
   }

   public static void initAsinTable() {
      field_F = new float[65536];

      for (int var0 = 0; var0 < 65536; var0++) {
         field_F[var0] = (float)Math.asin((double)var0 / 32767.5 - 1.0);
      }

      for (int var1 = -1; var1 < 2; var1++) {
         field_F[(int)(((double)var1 + 1.0) * 32767.5) & 65535] = (float)Math.asin((double)var1);
      }
   }

   static {
      ЪЩ = 0.0F;
      Ъж = 0.0F;
      ЪХ = 0.0F;
   }
}
