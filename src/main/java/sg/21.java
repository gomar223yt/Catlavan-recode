package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import java.util.List;
import java.util.stream.IntStream;

public class 21 implements 7Е {
   DoubleList field_242931_b;
   Iу[] octaves;
   double field_227461_c_;
   double field_227460_b_;

   private static Pair func_242933_a(IntSortedSet var0) {
      if (var0.isEmpty()) {
         throw new IllegalArgumentException("Need some octaves!");
      } else {
         int var1 = -var0.firstInt();
         int var2 = var0.lastInt();
         int var3 = var1 + var2 + 1;
         if (var3 < 1) {
            throw new IllegalArgumentException("Total number of octaves needs to be >= 1");
         } else {
            DoubleArrayList var4 = new DoubleArrayList(new double[var3]);
            IntBidirectionalIterator var5 = var0.iterator();

            while (var5.hasNext()) {
               int var6 = var5.nextInt();
               var4.set(var6 + var1, 1.0);
            }

            return Pair.of(-var1, var4);
         }
      }
   }

   private _1/* $VF was: 21*/(Ъ9 var1, Pair var2) {
      int var3 = (Integer)var2.getFirst();
      this.field_242931_b = (DoubleList)var2.getSecond();
      Iу var4 = new Iу(var1);
      int var5 = this.field_242931_b.size();
      int var6 = -var3;
      this.octaves = new Iу[var5];
      if (var6 >= 0 && var6 < var5) {
         double var7 = this.field_242931_b.getDouble(var6);
         if (var7 != 0.0) {
            this.octaves[var6] = var4;
         }
      }

      for (int var13 = var6 - 1; var13 >= 0; var13--) {
         if (var13 < var5) {
            double var8 = this.field_242931_b.getDouble(var13);
            if (var8 != 0.0) {
               this.octaves[var13] = new Iу(var1);
            } else {
               var1.skip(262);
            }
         } else {
            var1.skip(262);
         }
      }

      if (var6 < var5 - 1) {
         long var14 = (long)(var4.func_215456_a(0.0, 0.0, 0.0, 0.0, 0.0) * 9.223372E18F);
         Ъ9 var9 = new Ъ9(var14);

         for (int var10 = var6 + 1; var10 < var5; var10++) {
            if (var10 >= 0) {
               double var11 = this.field_242931_b.getDouble(var10);
               if (var11 != 0.0) {
                  this.octaves[var10] = new Iу(var9);
               } else {
                  var9.skip(262);
               }
            } else {
               var9.skip(262);
            }
         }
      }

      this.field_227461_c_ = Math.pow(2.0, (double)(-var6));
      this.field_227460_b_ = Math.pow(2.0, (double)(var5 - 1)) / (Math.pow(2.0, (double)var5) - 1.0);
   }

   public Iу getOctave(int var1) {
      return this.octaves[this.octaves.length - 1 - var1];
   }

   public double getValue(double var1, double var3, double var5, double var7, double var9, boolean var11) {
      double var12 = 0.0;
      double var14 = this.field_227461_c_;
      double var16 = this.field_227460_b_;

      for (int var18 = 0; var18 < this.octaves.length; var18++) {
         Iу var19 = this.octaves[var18];
         if (var19 != null) {
            var12 += this.field_242931_b.getDouble(var18)
               * var19.func_215456_a(
                  maintainPrecision(var1 * var14),
                  var11 ? -var19.yCoord : maintainPrecision(var3 * var14),
                  maintainPrecision(var5 * var14),
                  var7 * var14,
                  var9 * var14
               )
               * var16;
         }

         var14 *= 2.0;
         var16 /= 2.0;
      }

      return var12;
   }

   public static 21 func_242932_a(Ъ9 var0, int var1, DoubleList var2) {
      return new 21(var0, Pair.of(var1, var2));
   }

   public double func_205563_a(double var1, double var3, double var5) {
      return this.getValue(var1, var3, var5, 0.0, 0.0, false);
   }

   public _1/* $VF was: 21*/(Ъ9 var1, IntStream var2) {
      this(var1, var2.boxed().collect(ImmutableList.toImmutableList()));
   }

   public _1/* $VF was: 21*/(Ъ9 var1, List var2) {
      this(var1, new IntRBTreeSet(var2));
   }

   private _1/* $VF was: 21*/(Ъ9 var1, IntSortedSet var2) {
      this(var1, func_242933_a(var2));
   }

   public static double maintainPrecision(double var0) {
      return var0 - (double)УХ.lfloor(var0 / 3.3554432E7 + 0.5) * 3.3554432E7;
   }

   @Override
   public double noiseAt(double var1, double var3, double var5, double var7) {
      return this.getValue(var1, var3, 0.0, var5, var7, false);
   }
}
