package sg;

import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import java.util.List;
import java.util.stream.IntStream;

public class ВЭ implements 7Е {
   double field_227463_c_;
   double field_227462_b_;
   1I[] noiseLevels;

   public double noiseAt(double var1, double var3, boolean var5) {
      double var6 = 0.0;
      double var8 = this.field_227463_c_;
      double var10 = this.field_227462_b_;

      for (1I var15 : this.noiseLevels) {
         if (var15 != null) {
            var6 += var15.getValue(var1 * var8 + (var5 ? var15.xo : 0.0), var3 * var8 + (var5 ? var15.yo : 0.0)) * var10;
         }

         var8 /= 2.0;
         var10 *= 2.0;
      }

      return var6;
   }

   public ВЭ(Ъ9 var1, IntStream var2) {
      this(var1, var2.boxed().collect(ImmutableList.toImmutableList()));
   }

   @Override
   public double noiseAt(double var1, double var3, double var5, double var7) {
      return this.noiseAt(var1, var3, true) * 0.55;
   }

   public ВЭ(Ъ9 var1, List var2) {
      this(var1, new IntRBTreeSet(var2));
   }

   private ВЭ(Ъ9 var1, IntSortedSet var2) {
      if (var2.isEmpty()) {
         throw new IllegalArgumentException("Need some octaves!");
      } else {
         int var3 = -var2.firstInt();
         int var4 = var2.lastInt();
         int var5 = var3 + var4 + 1;
         if (var5 < 1) {
            throw new IllegalArgumentException("Total number of octaves needs to be >= 1");
         } else {
            1I var6 = new 1I(var1);
            int var7 = var4;
            this.noiseLevels = new 1I[var5];
            if (var4 >= 0 && var4 < var5 && var2.contains(0)) {
               this.noiseLevels[var4] = var6;
            }

            for (int var8 = var4 + 1; var8 < var5; var8++) {
               if (var8 >= 0 && var2.contains(var7 - var8)) {
                  this.noiseLevels[var8] = new 1I(var1);
               } else {
                  var1.skip(262);
               }
            }

            if (var4 > 0) {
               long var12 = (long)(var6.func_227464_a_(var6.xo, var6.yo, var6.zo) * 9.223372E18F);
               Ъ9 var10 = new Ъ9(var12);

               for (int var11 = var7 - 1; var11 >= 0; var11--) {
                  if (var11 < var5 && var2.contains(var7 - var11)) {
                     this.noiseLevels[var11] = new 1I(var10);
                  } else {
                     var10.skip(262);
                  }
               }
            }

            this.field_227463_c_ = Math.pow(2.0, (double)var4);
            this.field_227462_b_ = 1.0 / (Math.pow(2.0, (double)var5) - 1.0);
         }
      }
   }
}
