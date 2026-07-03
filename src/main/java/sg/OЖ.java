package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class OЖ extends йЛ implements Function {
   Codec field_236747_c_;

   @Override
   protected кр func_230371_a_() {
      return кр.field_236767_f_;
   }

   public OЖ(АЧ var1, АЧ var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return УХ.squareFloat((float)var2 + 0.5F) + УХ.squareFloat((float)var4 + 0.5F) > (float)(var5 * var5);
   }

   public static void жЮ() {
      field_236747_c_ = RecordCodecBuilder.create(var0 -> func_236740_a_(var0).apply(var0, OЖ::new));
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      for (int var11 = var9; var11 >= var9 - var6; var11--) {
         int var12 = var7 + (var11 != var9 && var11 != var9 - var6 ? 1 : 0);
         this.func_236753_a_(var1, var2, var3, var5.func_236763_a_(), var12, var8, var11, var5.func_236765_c_(), var10);
      }
   }
}
