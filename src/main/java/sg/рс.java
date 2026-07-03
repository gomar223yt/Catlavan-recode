package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.serialization.Codec;
import java.util.Comparator;
import java.util.Random;
import java.util.function.Function;

public abstract class рс extends Ю4 implements Function {
   ImmutableMap field_237171_b_ = ImmutableMap.of();
   ImmutableMap field_237172_c_ = ImmutableMap.of();
   long field_237170_a_;
   21 field_237173_d_;

   private static ImmutableMap func_237175_a_(ImmutableList var0, long var1) {
      Builder var3 = new Builder();
      UnmodifiableIterator var4 = var0.iterator();

      while (var4.hasNext()) {
         йщ var5 = (йщ)var4.next();
         var3.put(var5, new 21(new Ъ9(var1), ImmutableList.of(-4)));
         var1++;
      }

      return var3.build();
   }

   public рс(Codec var1) {
      super(var1);
   }

   protected abstract ImmutableList func_230387_a_();

   @Override
   public void setSeed(long var1) {
      if (this.field_237170_a_ != var1 || this.field_237173_d_ == null || this.field_237171_b_.isEmpty() || this.field_237172_c_.isEmpty()) {
         this.field_237171_b_ = func_237175_a_(this.func_230387_a_(), var1);
         this.field_237172_c_ = func_237175_a_(this.func_230388_b_(), var1 + (long)this.field_237171_b_.size());
         this.field_237173_d_ = new 21(new Ъ9(var1 + (long)this.field_237171_b_.size() + (long)this.field_237172_c_.size()), ImmutableList.of(0));
      }

      this.field_237170_a_ = var1;
   }

   protected abstract йщ func_230389_c_();

   protected abstract ImmutableList func_230388_b_();

   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      int var15 = var11 + 1;
      int var16 = var4 & 15;
      int var17 = var5 & 15;
      int var18 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      int var19 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      double var20 = 0.03125;
      boolean var22 = this.field_237173_d_.func_205563_a((double)var4 * 0.03125, 109.0, (double)var5 * 0.03125) * 75.0 + var1.nextDouble() > 0.0;
      йщ var23 = (йщ)this.field_237172_c_
         .entrySet()
         .stream()
         .max(Comparator.comparing(var3x -> ((21)var3x.getValue()).func_205563_a((double)var4, (double)var11, (double)var5)))
         .get()
         .getKey();
      йщ var24 = (йщ)this.field_237171_b_
         .entrySet()
         .stream()
         .max(Comparator.comparing(var3x -> ((21)var3x.getValue()).func_205563_a((double)var4, (double)var11, (double)var5)))
         .get()
         .getKey();
      цМ$Л var25 = new цМ$Л();
      йщ var26 = var2.getBlockState(var25.setPos(var16, 128, var17));

      for (int var27 = 127; var27 >= 0; var27--) {
         var25.setPos(var16, var27, var17);
         йщ var28 = var2.getBlockState(var25);
         if (var26.isIn(var9.getBlock()) && (var28.isAir() || var28 == var10)) {
            for (int var29 = 0; var29 < var18; var29++) {
               var25.move(弟l.UP);
               if (!var2.getBlockState(var25).isIn(var9.getBlock())) {
                  break;
               }

               var2.setBlockState(var25, var23, false);
            }

            var25.setPos(var16, var27, var17);
         }

         if ((var26.isAir() || var26 == var10) && var28.isIn(var9.getBlock())) {
            for (int var30 = 0; var30 < var19 && var2.getBlockState(var25).isIn(var9.getBlock()); var30++) {
               if (var22 && var27 >= var15 - 4 && var27 <= var15 + 1) {
                  var2.setBlockState(var25, this.func_230389_c_(), false);
               } else {
                  var2.setBlockState(var25, var24, false);
               }

               var25.move(弟l.DOWN);
            }
         }

         var26 = var28;
      }
   }
}
