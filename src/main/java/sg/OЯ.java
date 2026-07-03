package sg;

import com.google.common.math.DoubleMath;
import com.google.common.math.IntMath;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Stream;

public final class OЯ {
   static 9Ы EMPTY;
   static 9Ы FULL_CUBE;
   9Ы INFINITY;

   public static 9Ы or(9Ы var0, 9Ы... var1) {
      return Arrays.stream(var1).reduce(var0, OЯ::or);
   }

   private static int getDifferenceFloored(double var0, double var2, double var4) {
      return var0 > 0.0 ? УХ.floor(var4 + var0) + 1 : УХ.floor(var2 + var0) - 1;
   }

   public static 9Ы or(9Ы var0, 9Ы var1) {
      return combineAndSimplify(var0, var1, 弟3.OR);
   }

   public static boolean doAdjacentCubeSidesFillSquare(9Ы var0, 9Ы var1, 弟l var2) {
      if (var0 != fullCube() && var1 != fullCube()) {
         弟l$ы var3 = var2.getAxis();
         弟l$ж var4 = var2.getAxisDirection();
         9Ы var5 = var4 == 弟l$ж.POSITIVE ? var0 : var1;
         9Ы var6 = var4 == 弟l$ж.POSITIVE ? var1 : var0;
         if (!DoubleMath.fuzzyEquals(var5.getEnd(var3), 1.0, 1.0E-7)) {
            var5 = empty();
         }

         if (!DoubleMath.fuzzyEquals(var6.getStart(var3), 0.0, 1.0E-7)) {
            var6 = empty();
         }

         return !compare(fullCube(), combine(new 31(var5, var3, var5.part.getSize(var3) - 1), new 31(var6, var3, 0), 弟3.OR), 弟3.ONLY_FIRST);
      } else {
         return true;
      }
   }

   public static 9Ы empty() {
      return EMPTY;
   }

   public static 9Ы create(double var0, double var2, double var4, double var6, double var8, double var10) {
      return create(new эл(var0, var2, var4, var6, var8, var10));
   }

   public static 9Ы getFaceShape(9Ы var0, 弟l var1) {
      if (var0 == fullCube()) {
         return fullCube();
      } else {
         弟l$ы var2 = var1.getAxis();
         boolean var3;
         int var4;
         if (var1.getAxisDirection() == 弟l$ж.POSITIVE) {
            var3 = DoubleMath.fuzzyEquals(var0.getEnd(var2), 1.0, 1.0E-7);
            var4 = var0.part.getSize(var2) - 1;
         } else {
            var3 = DoubleMath.fuzzyEquals(var0.getStart(var2), 0.0, 1.0E-7);
            var4 = 0;
         }

         return (9Ы)(!var3 ? empty() : new 31(var0, var2, var4));
      }
   }

   public static boolean compare(9Ы var0, 9Ы var1, 弟3 var2) {
      if (var2.apply(false, false)) {
         throw (IllegalArgumentException)诶У.pauseDevMode(new IllegalArgumentException());
      } else if (var0 == var1) {
         return var2.apply(true, true);
      } else if (var0.isEmpty()) {
         return var2.apply(false, !var1.isEmpty());
      } else if (var1.isEmpty()) {
         return var2.apply(!var0.isEmpty(), false);
      } else {
         boolean var3 = var2.apply(true, false);
         boolean var4 = var2.apply(false, true);

         for (弟l$ы var8 : Цу.AXES) {
            if (var0.getEnd(var8) < var1.getStart(var8) - 1.0E-7) {
               return var3 || var4;
            }

            if (var1.getEnd(var8) < var0.getStart(var8) - 1.0E-7) {
               return var3 || var4;
            }
         }

         3н var9 = makeListMerger(1, var0.getValues(弟l$ы.X), var1.getValues(弟l$ы.X), var3, var4);
         3н var10 = makeListMerger(var9.func_212435_a().size() - 1, var0.getValues(弟l$ы.Y), var1.getValues(弟l$ы.Y), var3, var4);
         3н var11 = makeListMerger(
            (var9.func_212435_a().size() - 1) * (var10.func_212435_a().size() - 1), var0.getValues(弟l$ы.Z), var1.getValues(弟l$ы.Z), var3, var4
         );
         return join(var9, var10, var11, var0.part, var1.part, var2);
      }
   }

   protected static 3н makeListMerger(int var0, DoubleList var1, DoubleList var2, boolean var3, boolean var4) {
      int var5 = var1.size() - 1;
      int var6 = var2.size() - 1;
      if (var1 instanceof п0 && var2 instanceof п0) {
         long var7 = lcm(var5, var6);
         if ((long)var0 * var7 <= 256L) {
            return new ыЙ(var5, var6);
         }
      }

      if (var1.getDouble(var5) < var2.getDouble(0) - 1.0E-7) {
         return new Жм(var1, var2, false);
      } else if (var2.getDouble(var6) < var1.getDouble(0) - 1.0E-7) {
         return new Жм(var2, var1, true);
      } else if (var5 != var6 || !Objects.equals(var1, var2)) {
         return new Чя(var1, var2, var3, var4);
      } else if (var1 instanceof Оу) {
         return (3н)var1;
      } else {
         return (3н)(var2 instanceof Оу ? (3н)var2 : new Оу(var1));
      }
   }

   public static 9Ы create(эл var0) {
      int var1 = getPrecisionBits(var0.minX, var0.maxX);
      int var2 = getPrecisionBits(var0.minY, var0.maxY);
      int var3 = getPrecisionBits(var0.minZ, var0.maxZ);
      if (var1 >= 0 && var2 >= 0 && var3 >= 0) {
         if (var1 == 0 && var2 == 0 && var3 == 0) {
            return var0.contains(0.5, 0.5, 0.5) ? fullCube() : empty();
         } else {
            int var4 = 1 << var1;
            int var5 = 1 << var2;
            int var6 = 1 << var3;
            int var7 = (int)Math.round(var0.minX * (double)var4);
            int var8 = (int)Math.round(var0.maxX * (double)var4);
            int var9 = (int)Math.round(var0.minY * (double)var5);
            int var10 = (int)Math.round(var0.maxY * (double)var5);
            int var11 = (int)Math.round(var0.minZ * (double)var6);
            int var12 = (int)Math.round(var0.maxZ * (double)var6);
            с0 var13 = new с0(var4, var5, var6, var7, var9, var11, var8, var10, var12);

            for (long var14 = (long)var7; var14 < (long)var8; var14++) {
               for (long var16 = (long)var9; var16 < (long)var10; var16++) {
                  for (long var18 = (long)var11; var18 < (long)var12; var18++) {
                     var13.setFilled((int)var14, (int)var16, (int)var18, false, true);
                  }
               }
            }

            return new дв(var13);
         }
      } else {
         return new ПЗ(FULL_CUBE.part, new double[]{var0.minX, var0.maxX}, new double[]{var0.minY, var0.maxY}, new double[]{var0.minZ, var0.maxZ});
      }
   }

   public static double getAllowedOffset(弟l$ы var0, эл var1, да var2, double var3, 弟н var5, Stream var6) {
      return getAllowedOffset(var1, var2, var3, var5, Цу.from(var0, 弟l$ы.Z), var6);
   }

   protected static long lcm(int var0, int var1) {
      return (long)var0 * (long)(var1 / IntMath.gcd(var0, var1));
   }

   public static 9Ы fullCube() {
      return FULL_CUBE;
   }

   private static int getPrecisionBits(double var0, double var2) {
      if (!(var0 < -1.0E-7) && !(var2 > 1.0000001)) {
         for (int var4 = 0; var4 <= 3; var4++) {
            double var5 = var0 * (double)(1 << var4);
            double var7 = var2 * (double)(1 << var4);
            boolean var9 = Math.abs(var5 - Math.floor(var5)) < 1.0E-7;
            boolean var10 = Math.abs(var7 - Math.floor(var7)) < 1.0E-7;
            if (var9 && var10) {
               return var4;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private static boolean join(3н var0, 3н var1, 3н var2, Ц4 var3, Ц4 var4, 弟3 var5) {
      return !var0.forMergedIndexes(
         (var5x, var6, var7) -> var1.forMergedIndexes(
               (var6x, var7x, var8) -> var2.forMergedIndexes(
                     (var7xx, var8x, var9) -> !var5.apply(var3.contains(var5x, var6x, var7xx), var4.contains(var6, var7x, var8x))
                  )
            )
      );
   }

   public static double getAllowedOffset(弟l$ы var0, эл var1, Stream var2, double var3) {
      Iterator var5 = var2.iterator();

      while (var5.hasNext()) {
         if (Math.abs(var3) < 1.0E-7) {
            return 0.0;
         }

         var3 = ((9Ы)var5.next()).getAllowedOffset(var0, var1, var3);
      }

      return var3;
   }

   private static double getAllowedOffset(эл var0, да var1, double var2, 弟н var4, Цу var5, Stream var6) {
      if (var0.getXSize() < 1.0E-6 || var0.getYSize() < 1.0E-6 || var0.getZSize() < 1.0E-6) {
         return var2;
      } else if (Math.abs(var2) < 1.0E-7) {
         return 0.0;
      } else {
         Цу var7 = var5.reverse();
         弟l$ы var8 = var7.rotate(弟l$ы.X);
         弟l$ы var9 = var7.rotate(弟l$ы.Y);
         弟l$ы var10 = var7.rotate(弟l$ы.Z);
         цМ$Л var11 = new цМ$Л();
         int var12 = УХ.floor(var0.getMin(var8) - 1.0E-7) - 1;
         int var13 = УХ.floor(var0.getMax(var8) + 1.0E-7) + 1;
         int var14 = УХ.floor(var0.getMin(var9) - 1.0E-7) - 1;
         int var15 = УХ.floor(var0.getMax(var9) + 1.0E-7) + 1;
         double var16 = var0.getMin(var10) - 1.0E-7;
         double var18 = var0.getMax(var10) + 1.0E-7;
         boolean var20 = var2 > 0.0;
         int var21 = var20 ? УХ.floor(var0.getMax(var10) - 1.0E-7) - 1 : УХ.floor(var0.getMin(var10) + 1.0E-7) + 1;
         int var22 = getDifferenceFloored(var2, var16, var18);
         int var23 = var20 ? 1 : -1;

         for (int var24 = var21; var20 ? var24 <= var22 : var24 >= var22; var24 += var23) {
            for (int var25 = var12; var25 <= var13; var25++) {
               for (int var26 = var14; var26 <= var15; var26++) {
                  int var27 = 0;
                  if (var25 == var12 || var25 == var13) {
                     var27++;
                  }

                  if (var26 == var14 || var26 == var15) {
                     var27++;
                  }

                  if (var24 == var21 || var24 == var22) {
                     var27++;
                  }

                  if (var27 < 3) {
                     var11.setPos(var7, var25, var26, var24);
                     йщ var28 = var1.getBlockState(var11);
                     if ((var27 != 1 || var28.isCollisionShapeLargerThanFullBlock()) && (var27 != 2 || var28.isIn(Рщ.MOVING_PISTON))) {
                        var2 = var28.getCollisionShape(var1, var11, var4)
                           .getAllowedOffset(var10, var0.offset((double)(-var11.getX()), (double)(-var11.getY()), (double)(-var11.getZ())), var2);
                        if (Math.abs(var2) < 1.0E-7) {
                           return 0.0;
                        }

                        var22 = getDifferenceFloored(var2, var16, var18);
                     }
                  }
               }
            }
         }

         double[] var29 = new double[]{var2};
         var6.forEach(var3 -> var29[0] = var3.getAllowedOffset(var10, var0, var29[0]));
         return var29[0];
      }
   }

   public static void __/* $VF was: 6_*/() {
      FULL_CUBE = (9Ы)诶У.make(() -> {
         с0 var0 = new с0(1, 1, 1);
         var0.setFilled(0, 0, 0, true, true);
         return new дв(var0);
      });
      INFINITY = create(
         Double.NEGATIVE_INFINITY,
         Double.NEGATIVE_INFINITY,
         Double.NEGATIVE_INFINITY,
         Double.POSITIVE_INFINITY,
         Double.POSITIVE_INFINITY,
         Double.POSITIVE_INFINITY
      );
      EMPTY = new ПЗ(new с0(0, 0, 0), new DoubleArrayList(new double[]{0.0}), new DoubleArrayList(new double[]{0.0}), new DoubleArrayList(new double[]{0.0}));
   }

   public static boolean isCubeSideCovered(9Ы var0, 9Ы var1, 弟l var2) {
      if (var0 == fullCube() && var1 == fullCube()) {
         return true;
      } else if (var1.isEmpty()) {
         return false;
      } else {
         弟l$ы var3 = var2.getAxis();
         弟l$ж var4 = var2.getAxisDirection();
         9Ы var5 = var4 == 弟l$ж.POSITIVE ? var0 : var1;
         9Ы var6 = var4 == 弟l$ж.POSITIVE ? var1 : var0;
         弟3 var7 = var4 == 弟l$ж.POSITIVE ? 弟3.ONLY_FIRST : 弟3.ONLY_SECOND;
         return DoubleMath.fuzzyEquals(var5.getEnd(var3), 1.0, 1.0E-7)
            && DoubleMath.fuzzyEquals(var6.getStart(var3), 0.0, 1.0E-7)
            && !compare(new 31(var5, var3, var5.part.getSize(var3) - 1), new 31(var6, var3, 0), var7);
      }
   }

   public static boolean faceShapeCovers(9Ы var0, 9Ы var1) {
      if (var0 == fullCube() || var1 == fullCube()) {
         return true;
      } else {
         return var0.isEmpty() && var1.isEmpty() ? false : !compare(fullCube(), combine(var0, var1, 弟3.OR), 弟3.ONLY_FIRST);
      }
   }

   public static 9Ы combine(9Ы var0, 9Ы var1, 弟3 var2) {
      if (var2.apply(false, false)) {
         throw (IllegalArgumentException)诶У.pauseDevMode(new IllegalArgumentException());
      } else if (var0 == var1) {
         return var2.apply(true, true) ? var0 : empty();
      } else {
         boolean var3 = var2.apply(true, false);
         boolean var4 = var2.apply(false, true);
         if (var0.isEmpty()) {
            return var4 ? var1 : empty();
         } else if (var1.isEmpty()) {
            return var3 ? var0 : empty();
         } else {
            3н var5 = makeListMerger(1, var0.getValues(弟l$ы.X), var1.getValues(弟l$ы.X), var3, var4);
            3н var6 = makeListMerger(var5.func_212435_a().size() - 1, var0.getValues(弟l$ы.Y), var1.getValues(弟l$ы.Y), var3, var4);
            3н var7 = makeListMerger(
               (var5.func_212435_a().size() - 1) * (var6.func_212435_a().size() - 1), var0.getValues(弟l$ы.Z), var1.getValues(弟l$ы.Z), var3, var4
            );
            с0 var8 = с0.func_197852_a(var0.part, var1.part, var5, var6, var7, var2);
            return (9Ы)(var5 instanceof ыЙ && var6 instanceof ыЙ && var7 instanceof ыЙ
               ? new дв(var8)
               : new ПЗ(var8, var5.func_212435_a(), var6.func_212435_a(), var7.func_212435_a()));
         }
      }
   }

   public static 9Ы combineAndSimplify(9Ы var0, 9Ы var1, 弟3 var2) {
      return combine(var0, var1, var2).simplify();
   }
}
