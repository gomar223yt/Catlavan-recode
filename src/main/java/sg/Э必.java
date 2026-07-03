package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class Э必 extends йЛ implements Function {
   Codec field_236743_c_;

   public static void Э诶衣() {
      field_236743_c_ = RecordCodecBuilder.create(var0 -> func_236740_a_(var0).apply(var0, Э必::new));
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var2 == var5 && var4 == var5 && var1.nextInt(2) == 0;
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      for (int var11 = var9; var11 >= var9 - var6; var11--) {
         int var12 = var7 + var5.func_236764_b_() - 1 - var11;
         this.func_236753_a_(var1, var2, var3, var5.func_236763_a_(), var12, var8, var11, var5.func_236765_c_(), var10);
      }
   }

   @Override
   protected кр func_230371_a_() {
      return кр.field_236766_e_;
   }

   public Э必(АЧ var1, АЧ var2, int var3) {
      super(var1, var2, var3);
   }
}
