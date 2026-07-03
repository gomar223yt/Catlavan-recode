package sg;

import com.mojang.datafixers.Products.P3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class йЛ extends З5 implements Function {
   int field_236739_b_;
   Codec field_236738_a_;

   public йЛ(АЧ var1, АЧ var2, int var3) {
      super(var1, var2);
      this.field_236739_b_ = var3;
   }

   public static void 诶п() {
      field_236738_a_ = RecordCodecBuilder.create(var0 -> func_236740_a_(var0).apply(var0, йЛ::new));
   }

   @Override
   protected boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      return var2 == var5 && var4 == var5 && (var1.nextInt(2) == 0 || var3 == 0);
   }

   protected static P3 func_236740_a_(Instance var0) {
      return func_242830_b(var0).and(Codec.intRange(0, 16).fieldOf("height").forGetter(var0x -> var0x.field_236739_b_));
   }

   @Override
   public int func_230374_a_(Random var1, int var2, 6Г var3) {
      return this.field_236739_b_;
   }

   @Override
   protected void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10) {
      for (int var11 = var9; var11 >= var9 - var6; var11--) {
         int var12 = Math.max(var7 + var5.func_236764_b_() - 1 - var11 / 2, 0);
         this.func_236753_a_(var1, var2, var3, var5.func_236763_a_(), var12, var8, var11, var5.func_236765_c_(), var10);
      }
   }

   @Override
   protected кр func_230371_a_() {
      return кр.BLOB;
   }
}
