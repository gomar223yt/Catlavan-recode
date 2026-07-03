package sg;

import catlavan.util.MathUtil2;
import java.util.Random;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import org.apache.commons.lang3.math.NumberUtils;

public class УХ implements Consumer {
   static Random RANDOM;
   float SQRT_2;
   float PI;
   float PI2;
   float PId2;
   float radToIndex;
   float deg2Rad;
   float[] SIN_TABLE_FAST;
   static boolean fastMath = false;
   static float[] SIN_TABLE;
   static int[] MULTIPLY_DE_BRUIJN_BIT_POSITION;
   static double FRAC_BIAS = 1.7592186E13F;
   static double[] ASINE_TAB;
   static double[] COS_TAB;

   public static UUID getRandomUUID() {
      return getRandomUUID(RANDOM);
   }

   public static double positiveModulo(double var0, double var2) {
      return (var0 % var2 + var2) % var2;
   }

   public static double clamp(double var0, double var2, double var4) {
      if (var0 < var2) {
         return var2;
      } else {
         return var0 > var4 ? var4 : var0;
      }
   }

   public static int floor(float var0) {
      int var1 = (int)var0;
      return var0 < (float)var1 ? var1 - 1 : var1;
   }

   public static int hsvToRGB(float var0, float var1, float var2) {
      int var3 = (int)(var0 * 6.0F) % 6;
      float var4 = var0 * 6.0F - (float)var3;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var4 * var1);
      float var7 = var2 * (1.0F - (1.0F - var4) * var1);
      float var8;
      float var9;
      float var10;
      switch (var3) {
         case 0:
            var8 = var2;
            var9 = var7;
            var10 = var5;
            break;
         case 1:
            var8 = var6;
            var9 = var2;
            var10 = var5;
            break;
         case 2:
            var8 = var5;
            var9 = var2;
            var10 = var7;
            break;
         case 3:
            var8 = var5;
            var9 = var6;
            var10 = var2;
            break;
         case 4:
            var8 = var7;
            var9 = var5;
            var10 = var2;
            break;
         case 5:
            var8 = var2;
            var9 = var5;
            var10 = var6;
            break;
         default:
            throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + var0 + ", " + var1 + ", " + var2);
      }

      int var11 = clamp((int)(var8 * 255.0F), 0, 255);
      int var12 = clamp((int)(var9 * 255.0F), 0, 255);
      int var13 = clamp((int)(var10 * 255.0F), 0, 255);
      return var11 << 16 | var12 << 8 | var13;
   }

   public static float approach(float var0, float var1, float var2) {
      var2 = abs(var2);
      return var0 < var1 ? clamp(var0 + var2, var0, var1) : clamp(var0 - var2, var1, var0);
   }

   public static float positiveModulo(float var0, float var1) {
      return (var0 % var1 + var1) % var1;
   }

   public static int roundUp(int var0, int var1) {
      if (var1 == 0) {
         return 0;
      } else if (var0 == 0) {
         return var1;
      } else {
         if (var0 < 0) {
            var1 *= -1;
         }

         int var2 = var0 % var1;
         return var2 == 0 ? var0 : var0 + var1 - var2;
      }
   }

   public static int rgb(int var0, int var1, int var2) {
      int var3 = (var0 << 8) + var1;
      return (var3 << 8) + var2;
   }

   public static void IШ() {
      SQRT_2 = sqrt(2.0F);
      PI = MathUtil2.roundToFloat(Math.PI);
      PI2 = MathUtil2.roundToFloat(Math.PI * 2);
      PId2 = MathUtil2.roundToFloat(Math.PI / 2);
      radToIndex = MathUtil2.roundToFloat(651.8986469044033);
      deg2Rad = MathUtil2.roundToFloat(Math.PI / 180.0);
      SIN_TABLE_FAST = new float[4096];
      fastMath = false;
      SIN_TABLE = (float[])诶У.make(new float[65536], var0x -> {
         for (int var1x = 0; var1x < var0x.length; var1x++) {
            var0x[var1x] = (float)Math.sin((double)var1x * Math.PI * 2.0 / 65536.0);
         }
      });
      RANDOM = new Random();
      MULTIPLY_DE_BRUIJN_BIT_POSITION = new int[]{
         0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9
      };
      FRAC_BIAS = Double.longBitsToDouble(4805340802404319232L);
      ASINE_TAB = new double[257];
      COS_TAB = new double[257];

      for (int var0 = 0; var0 < 257; var0++) {
         double var1 = (double)var0 / 256.0;
         double var3 = Math.asin(var1);
         COS_TAB[var0] = Math.cos(var3);
         ASINE_TAB[var0] = var3;
      }

      for (int var5 = 0; var5 < SIN_TABLE_FAST.length; var5++) {
         SIN_TABLE_FAST[var5] = MathUtil2.roundToFloat(Math.sin((double)var5 * Math.PI * 2.0 / 4096.0));
      }
   }

   public static float frac(float var0) {
      return var0 - (float)floor(var0);
   }

   public static boolean epsilonEquals(float var0, float var1) {
      return Math.abs(var1 - var0) < 1.0E-5F;
   }

   public static double lerp2(double var0, double var2, double var4, double var6, double var8, double var10) {
      return lerp(var2, lerp(var0, var4, var6), lerp(var0, var8, var10));
   }

   public static float wrapSubtractDegrees(float var0, float var1) {
      return wrapDegrees(var1 - var0);
   }

   public static double average(long[] var0) {
      long var1 = 0L;

      for (long var6 : var0) {
         var1 += var6;
      }

      return (double)var1 / (double)var0.length;
   }

   public static float approachDegrees(float var0, float var1, float var2) {
      float var3 = wrapSubtractDegrees(var0, var1);
      return approach(var0, var0 + var3, var2);
   }

   public static double absMax(double var0, double var2) {
      if (var0 < 0.0) {
         var0 = -var0;
      }

      if (var2 < 0.0) {
         var2 = -var2;
      }

      return var0 > var2 ? var0 : var2;
   }

   public static double atan2(double var0, double var2) {
      double var4 = var2 * var2 + var0 * var0;
      if (Double.isNaN(var4)) {
         return Double.NaN;
      } else {
         boolean var6 = var0 < 0.0;
         if (var6) {
            var0 = -var0;
         }

         boolean var7 = var2 < 0.0;
         if (var7) {
            var2 = -var2;
         }

         boolean var8 = var0 > var2;
         if (var8) {
            double var9 = var2;
            var2 = var0;
            var0 = var9;
         }

         double var28 = fastInvSqrt(var4);
         var2 *= var28;
         var0 *= var28;
         double var11 = FRAC_BIAS + var0;
         int var13 = (int)Double.doubleToRawLongBits(var11);
         double var14 = ASINE_TAB[var13];
         double var16 = COS_TAB[var13];
         double var18 = var11 - FRAC_BIAS;
         double var20 = var0 * var16 - var2 * var18;
         double var22 = (6.0 + var20 * var20) * var20 * 0.16666666666666666;
         double var24 = var14 + var22;
         if (var8) {
            var24 = (Math.PI / 2) - var24;
         }

         if (var7) {
            var24 = Math.PI - var24;
         }

         if (var6) {
            var24 = -var24;
         }

         return var24;
      }
   }

   public static long getPositionRandom(3й var0) {
      return getCoordinateRandom(var0.getX(), var0.getY(), var0.getZ());
   }

   public static double fastInvSqrt(double var0) {
      double var2 = 0.5 * var0;
      long var4 = Double.doubleToRawLongBits(var0);
      var4 = 6910469410427058090L - (var4 >> 1);
      var0 = Double.longBitsToDouble(var4);
      return var0 * (1.5 - var2 * var0 * var0);
   }

   public static double func_233020_c_(double var0, double var2, double var4) {
      return (var0 - var2) / (var4 - var2);
   }

   public static int clamp(int var0, int var1, int var2) {
      if (var0 < var1) {
         return var1;
      } else {
         return var0 > var2 ? var2 : var0;
      }
   }

   public static float nextFloat(Random var0, float var1, float var2) {
      return var1 >= var2 ? var1 : var0.nextFloat() * (var2 - var1) + var1;
   }

   public static boolean isPowerOfTwo(int var0) {
      return var0 != 0 && (var0 & var0 - 1) == 0;
   }

   public static double clampedLerp(double var0, double var2, double var4) {
      if (var4 < 0.0) {
         return var0;
      } else {
         return var4 > 1.0 ? var2 : lerp(var4, var0, var2);
      }
   }

   public static int nextInt(Random var0, int var1, int var2) {
      return var1 >= var2 ? var1 : var0.nextInt(var2 - var1 + 1) + var1;
   }

   public static int fastFloor(double var0) {
      return (int)(var0 + 1024.0) - 1024;
   }

   public static int ceil(double var0) {
      int var2 = (int)var0;
      return var0 > (double)var2 ? var2 + 1 : var2;
   }

   public static int ceil(float var0) {
      int var1 = (int)var0;
      return var0 > (float)var1 ? var1 + 1 : var1;
   }

   public static int rgb(float var0, float var1, float var2) {
      return rgb(floor(var0 * 255.0F), floor(var1 * 255.0F), floor(var2 * 255.0F));
   }

   public static float degreesDifferenceAbs(float var0, float var1) {
      return abs(wrapSubtractDegrees(var0, var1));
   }

   public static double nextDouble(Random var0, double var1, double var3) {
      return var1 >= var3 ? var1 : var0.nextDouble() * (var3 - var1) + var1;
   }

   public static int wrapDegrees(int var0) {
      int var1 = var0 % 360;
      if (var1 >= 180) {
         var1 -= 360;
      }

      if (var1 < -180) {
         var1 += 360;
      }

      return var1;
   }

   public static int getInt(String var0, int var1) {
      return NumberUtils.toInt(var0, var1);
   }

   public static int smallestEncompassingPowerOfTwo(int var0) {
      int var1 = var0 - 1;
      var1 |= var1 >> 1;
      var1 |= var1 >> 2;
      var1 |= var1 >> 4;
      var1 |= var1 >> 8;
      var1 |= var1 >> 16;
      return var1 + 1;
   }

   public static int log2DeBruijn(int var0) {
      var0 = isPowerOfTwo(var0) ? var0 : smallestEncompassingPowerOfTwo(var0);
      return MULTIPLY_DE_BRUIJN_BIT_POSITION[(int)((long)var0 * 125613361L >> 27) & 31];
   }

   public static long getCoordinateRandom(int var0, int var1, int var2) {
      long var3 = (long)(var0 * 3129871) ^ (long)var2 * 116129781L ^ (long)var1;
      var3 = var3 * var3 * 42317861L + var3 * 11L;
      return var3 >> 16;
   }

   public static int log2(int var0) {
      return log2DeBruijn(var0) - (isPowerOfTwo(var0) ? 0 : 1);
   }

   public static float sin(float var0) {
      return fastMath ? SIN_TABLE_FAST[(int)(var0 * radToIndex) & 4095] : SIN_TABLE[(int)(var0 * 10430.378F) & 65535];
   }

   public static double perlinFade(double var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
   }

   public static float fastInvCubeRoot(float var0) {
      int var1 = Float.floatToIntBits(var0);
      var1 = 1419967116 - var1 / 3;
      float var2 = Float.intBitsToFloat(var1);
      var2 = 0.6666667F * var2 + 1.0F / (3.0F * var2 * var2 * var0);
      return 0.6666667F * var2 + 1.0F / (3.0F * var2 * var2 * var0);
   }

   public static double frac(double var0) {
      return var0 - (double)lfloor(var0);
   }

   public static int binarySearch(int var0, int var1, IntPredicate var2) {
      int var3 = var1 - var0;

      while (var3 > 0) {
         int var4 = var3 / 2;
         int var5 = var0 + var4;
         if (var2.test(var5)) {
            var3 = var4;
         } else {
            var0 = var5 + 1;
            var3 -= var4 + 1;
         }
      }

      return var0;
   }

   public static float cos(float var0) {
      return fastMath ? SIN_TABLE_FAST[(int)(var0 * radToIndex + 1024.0F) & 4095] : SIN_TABLE[(int)(var0 * 10430.378F + 16384.0F) & 65535];
   }

   public static float clamp(float var0, float var1, float var2) {
      if (var0 < var1) {
         return var1;
      } else {
         return var0 > var2 ? var2 : var0;
      }
   }

   public static double wrapDegrees(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   public static float interpolateAngle(float var0, float var1, float var2) {
      return var1 + var0 * wrapDegrees(var2 - var1);
   }

   public static float sqrt(double var0) {
      return (float)Math.sqrt(var0);
   }

   public static double lerp3(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18, double var20
   ) {
      return lerp(var4, lerp2(var0, var2, var6, var8, var10, var12), lerp2(var0, var2, var14, var16, var18, var20));
   }

   public static int normalizeAngle(int var0, int var1) {
      return Math.floorMod(var0, var1);
   }

   public static float func_233021_e_(float var0, float var1) {
      return (Math.abs(var0 % var1 - var1 * 0.5F) - var1 * 0.25F) / (var1 * 0.25F);
   }

   public static long clamp(long var0, long var2, long var4) {
      if (var0 < var2) {
         return var2;
      } else {
         return var0 > var4 ? var4 : var0;
      }
   }

   public static float rotLerp(float var0, float var1, float var2) {
      float var3 = var1 - var0;

      while (var3 < -180.0F) {
         var3 += 360.0F;
      }

      while (var3 >= 180.0F) {
         var3 -= 360.0F;
      }

      return var0 + var2 * var3;
   }

   public static int intFloorDiv(int var0, int var1) {
      return Math.floorDiv(var0, var1);
   }

   public static int signum(double var0) {
      if (var0 == 0.0) {
         return 0;
      } else {
         return var0 > 0.0 ? 1 : -1;
      }
   }

   public static float rotWrap(double var0) {
      while (var0 >= 180.0) {
         var0 -= 360.0;
      }

      while (var0 < -180.0) {
         var0 += 360.0;
      }

      return (float)var0;
   }

   public static float squareFloat(float var0) {
      return var0 * var0;
   }

   public static float wrapDegrees(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   public static long lfloor(double var0) {
      long var2 = (long)var0;
      return var0 < (double)var2 ? var2 - 1L : var2;
   }

   public static float abs(float var0) {
      return Math.abs(var0);
   }

   public static float fastInvSqrt(float var0) {
      float var1 = 0.5F * var0;
      int var2 = Float.floatToIntBits(var0);
      var2 = 1597463007 - (var2 >> 1);
      var0 = Float.intBitsToFloat(var2);
      return var0 * (1.5F - var1 * var0 * var0);
   }

   public static int abs(int var0) {
      return Math.abs(var0);
   }

   public static float func_219800_b(float var0, float var1, float var2) {
      float var3 = wrapSubtractDegrees(var0, var1);
      float var4 = clamp(var3, -var2, var2);
      return var1 - var4;
   }

   public static UUID getRandomUUID(Random var0) {
      long var1 = var0.nextLong() & -61441L | 16384L;
      long var3 = var0.nextLong() & 4611686018427387903L | Long.MIN_VALUE;
      return new UUID(var1, var3);
   }

   public static boolean epsilonEquals(double var0, double var2) {
      return Math.abs(var2 - var0) < 1.0E-5F;
   }

   public static double lerp(double var0, double var2, double var4) {
      return var2 + var0 * (var4 - var2);
   }

   public static float lerp(float var0, float var1, float var2) {
      return var1 + var0 * (var2 - var1);
   }

   public static float sin(double var0) {
      return fastMath ? SIN_TABLE_FAST[(int)(var0 * (double)radToIndex) & 4095] : SIN_TABLE[(int)(var0 * 10430.378F) & 65535];
   }

   public static float sqrt(float var0) {
      return (float)Math.sqrt((double)var0);
   }

   public static int floor(double var0) {
      int var2 = (int)var0;
      return var0 < (double)var2 ? var2 - 1 : var2;
   }

   public static int hash(int var0) {
      var0 ^= var0 >>> 16;
      var0 *= -2048144789;
      var0 ^= var0 >>> 13;
      var0 *= -1028477387;
      return var0 ^ var0 >>> 16;
   }

   static {
      SIN_BITS = 0;
      SIN_MASK = 0;
      SIN_COUNT = 0;
      SIN_COUNT_D4 = 0;
   }
}
