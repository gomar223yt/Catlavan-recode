package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class 弟 extends З5 implements Function {
   int field_236775_b_;
   Codec field_236774_a_;

   @Override
   protected кр func_230371_a_() {
      return кр.field_236768_g_;
   }

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return this.field_236775_b_;
   }

   public static void прн() {
      field_236774_a_ = RecordCodecBuilder.create(
         var0 -> func_242830_b(var0).and(Codec.intRange(0, 16).fieldOf("height").forGetter(var0x -> var0x.field_236775_b_)).apply(var0, 弟::new)
      );
   }

   public 弟(АЧ var1, АЧ var2, int var3) {
      super(var1, var2);
      this.field_236775_b_ = var3;
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var2 + var4 >= 7 ? true : var2 * var2 + var4 * var4 > var5 * var5;
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      int var11 = var5.func_236765_c_() ? var6 : 1 + var2.nextInt(2);

      for (int var12 = var9; var12 >= var9 - var11; var12--) {
         int var13 = var7 + var5.func_236764_b_() + 1 - var12;
         this.func_236753_a_(var1, var2, var3, var5.func_236763_a_(), var13, var8, var12, var5.func_236765_c_(), var10);
      }
   }
}
