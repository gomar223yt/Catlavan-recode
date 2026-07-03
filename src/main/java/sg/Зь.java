package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class Зь extends З5 implements Function {
   Codec field_236736_a_;

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return 0;
   }

   public static void аУ() {
      field_236736_a_ = RecordCodecBuilder.create(var0 -> func_242830_b(var0).apply(var0, Зь::new));
   }

   public Зь(АЧ var1, АЧ var2) {
      super(var1, var2);
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var3 == 0 ? (var2 > 1 || var4 > 1) && var2 != 0 && var4 != 0 : var2 == var5 && var4 == var5 && var5 > 0;
   }

   @Override
   protected кр func_230371_a_() {
      return кр.ACACIA;
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      boolean var11 = var5.func_236765_c_();
      цМ var12 = var5.func_236763_a_().up(var9);
      this.func_236753_a_(var1, var2, var3, var12, var7 + var5.func_236764_b_(), var8, -1 - var6, var11, var10);
      this.func_236753_a_(var1, var2, var3, var12, var7 - 1, var8, -var6, var11, var10);
      this.func_236753_a_(var1, var2, var3, var12, var7 + var5.func_236764_b_() - 1, var8, 0, var11, var10);
   }
}
