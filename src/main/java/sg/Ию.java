package sg;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;

public class Ию extends гЭ implements Supplier {
   Codec field_236859_a_;
   я9 field_227410_b_;

   public static void юЯЦ() {
      field_236859_a_ = я9.CODEC.fieldOf("provider").xmap(Ию::new, var0 -> var0.field_227410_b_).codec();
   }

   public Ию(я9 var1) {
      this.field_227410_b_ = var1;
   }

   @Override
   public void func_225576_a_(Яу var1, Random var2, List var3, List var4, Set var5, сЮ var6) {
      int var7 = ((цМ)var3.get(0)).getY();
      var3.stream().filter(var1x -> var1x.getY() == var7).forEach(var3x -> {
         this.func_227413_a_(var1, var2, var3x.west().north());
         this.func_227413_a_(var1, var2, var3x.east(2).north());
         this.func_227413_a_(var1, var2, var3x.west().south(2));
         this.func_227413_a_(var1, var2, var3x.east(2).south(2));

         for (int var4x = 0; var4x < 5; var4x++) {
            int var5x = var2.nextInt(64);
            int var6x = var5x % 8;
            int var7x = var5x / 8;
            if (var6x == 0 || var6x == 7 || var7x == 0 || var7x == 7) {
               this.func_227413_a_(var1, var2, var3x.add(-3 + var6x, 0, -3 + var7x));
            }
         }
      });
   }

   private void func_227413_a_(щ弟 var1, Random var2, цМ var3) {
      for (int var4 = -2; var4 <= 2; var4++) {
         for (int var5 = -2; var5 <= 2; var5++) {
            if (Math.abs(var4) != 2 || Math.abs(var5) != 2) {
               this.func_227414_b_(var1, var2, var3.add(var4, 0, var5));
            }
         }
      }
   }

   private void func_227414_b_(щ弟 var1, Random var2, цМ var3) {
      for (int var4 = 2; var4 >= -3; var4--) {
         цМ var5 = var3.up(var4);
         if (нЧ.isDirtAt(var1, var5)) {
            var1.setBlockState(var5, this.field_227410_b_.getBlockState(var2, var3), 19);
            break;
         }

         if (!нЧ.isAirAt(var1, var5) && var4 < 0) {
            break;
         }
      }
   }

   @Override
   protected ус func_230380_a_() {
      return ус.ALTER_GROUND;
   }
}
