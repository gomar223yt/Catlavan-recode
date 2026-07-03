package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class IО extends З5 implements Function {
   АЧ field_236780_c_;
   Codec field_236778_a_;

   public IО(АЧ var1, АЧ var2, АЧ var3) {
      super(var1, var2);
      this.field_236780_c_ = var3;
   }

   @Override
   protected кр func_230371_a_() {
      return кр.field_236769_h_;
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var2 + var4 >= 7 ? true : var2 * var2 + var4 * var4 > var5 * var5;
   }

   public static void ЖЮ() {
      field_236778_a_ = RecordCodecBuilder.create(
         var0 -> func_242830_b(var0).and(АЧ.func_242254_a(0, 16, 8).fieldOf("crown_height").forGetter(var0x -> var0x.field_236780_c_)).apply(var0, IО::new)
      );
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      цМ var11 = var5.func_236763_a_();
      int var12 = 0;

      for (int var13 = var11.getY() - var6 + var9; var13 <= var11.getY() + var9; var13++) {
         int var14 = var11.getY() - var13;
         int var15 = var7 + var5.func_236764_b_() + УХ.floor((float)var14 / (float)var6 * 3.5F);
         int var16;
         if (var14 > 0 && var15 == var12 && (var13 & 1) == 0) {
            var16 = var15 + 1;
         } else {
            var16 = var15;
         }

         this.func_236753_a_(var1, var2, var3, new цМ(var11.getX(), var13, var11.getZ()), var16, var8, 0, var5.func_236765_c_(), var10);
         var12 = var15;
      }
   }

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return this.field_236780_c_.func_242259_a(var1);
   }
}
