package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class аЫ extends З5 implements Function {
   Codec field_236745_a_;

   public аЫ(АЧ var1, АЧ var2) {
      super(var1, var2);
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      цМ var11 = var5.func_236763_a_().up(var9);
      boolean var12 = var5.func_236765_c_();
      if (var12) {
         this.func_236753_a_(var1, var2, var3, var11, var7 + 2, var8, -1, var12, var10);
         this.func_236753_a_(var1, var2, var3, var11, var7 + 3, var8, 0, var12, var10);
         this.func_236753_a_(var1, var2, var3, var11, var7 + 2, var8, 1, var12, var10);
         if (var2.nextBoolean()) {
            this.func_236753_a_(var1, var2, var3, var11, var7, var8, 2, var12, var10);
         }
      } else {
         this.func_236753_a_(var1, var2, var3, var11, var7 + 2, var8, -1, var12, var10);
         this.func_236753_a_(var1, var2, var3, var11, var7 + 1, var8, 0, var12, var10);
      }
   }

   @Override
   protected кр func_230371_a_() {
      return кр.field_236770_i_;
   }

   public static void гЦ() {
      field_236745_a_ = RecordCodecBuilder.create(var0 -> func_242830_b(var0).apply(var0, аЫ::new));
   }

   @Override
   protected boolean func_230375_b_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var3 == 0 && var6 && (var2 == -var5 || var2 >= var5) && (var4 == -var5 || var4 >= var5)
         ? true
         : super.func_230375_b_(var1, var2, var3, var4, var5, var6);
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (var3 == -1 && !var6) {
         return var2 == var5 && var4 == var5;
      } else {
         return var3 == 1 ? var2 + var4 > var5 * 2 - 2 : false;
      }
   }

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return 4;
   }
}
