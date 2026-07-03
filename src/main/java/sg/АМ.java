package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class АМ extends З5 implements Function {
   Codec field_236790_a_;
   АЧ field_236791_b_;

   @Override
   protected кр func_230371_a_() {
      return кр.SPRUCE;
   }

   public static void хК() {
      field_236790_a_ = RecordCodecBuilder.create(
         var0 -> func_242830_b(var0).and(АЧ.func_242254_a(0, 16, 8).fieldOf("trunk_height").forGetter(var0x -> var0x.field_236791_b_)).apply(var0, АМ::new)
      );
   }

   public АМ(АЧ var1, АЧ var2, АЧ var3) {
      super(var1, var2);
      this.field_236791_b_ = var3;
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var2 == var5 && var4 == var5 && var5 > 0;
   }

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return Math.max(4, var2 - this.field_236791_b_.func_242259_a(var1));
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      цМ var11 = var5.func_236763_a_();
      int var12 = var2.nextInt(2);
      int var13 = 1;
      byte var14 = 0;

      for (int var15 = var9; var15 >= -var6; var15--) {
         this.func_236753_a_(var1, var2, var3, var11, var12, var8, var15, var5.func_236765_c_(), var10);
         if (var12 >= var13) {
            var12 = var14;
            var14 = 1;
            var13 = Math.min(var13 + 1, var7 + var5.func_236764_b_());
         } else {
            var12++;
         }
      }
   }
}
