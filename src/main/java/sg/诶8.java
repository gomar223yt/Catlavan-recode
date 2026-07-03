package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class 诶8 extends З5 implements Function {
   Codec field_236784_a_;
   АЧ field_236785_b_;

   public static void д必() {
      field_236784_a_ = RecordCodecBuilder.create(
         var0 -> func_242830_b(var0).and(АЧ.func_242254_a(0, 16, 8).fieldOf("height").forGetter(var0x -> var0x.field_236785_b_)).apply(var0, 诶8::new)
      );
   }

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return this.field_236785_b_.func_242259_a(var1);
   }

   @Override
   protected кр func_230371_a_() {
      return кр.PINE;
   }

   @Override
   public int func_230376_a_(Random var1, int var2) {
      return super.func_230376_a_(var1, var2) + var1.nextInt(var2 + 1);
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var2 == var5 && var4 == var5 && var5 > 0;
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      int var11 = 0;

      for (int var12 = var9; var12 >= var9 - var6; var12--) {
         this.func_236753_a_(var1, var2, var3, var5.func_236763_a_(), var11, var8, var12, var5.func_236765_c_(), var10);
         if (var11 >= 1 && var12 == var9 - var6 + 1) {
            var11--;
         } else if (var11 < var7 + var5.func_236764_b_()) {
            var11++;
         }
      }
   }

   public 诶8(АЧ var1, АЧ var2, АЧ var3) {
      super(var1, var2);
      this.field_236785_b_ = var3;
   }
}
