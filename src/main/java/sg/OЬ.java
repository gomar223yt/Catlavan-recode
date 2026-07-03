package sg;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;
import java.util.function.Supplier;

public class OЬ extends 1з implements Function {
   Codec field_236832_a_;
   Either field_236839_c_;

   @Override
   protected КФ func_230379_a_(Х9 var1, сЮ var2, boolean var3) {
      КФ var4 = super.func_230379_a_(var1, var2, var3);
      var4.removeProcessor(яр.STRUCTURE_BLOCK);
      var4.addProcessor(яр.AIR_AND_STRUCTURE_BLOCK);
      return var4;
   }

   public static void ца() {
      field_236832_a_ = RecordCodecBuilder.create(var0 -> var0.group(func_236846_c_(), func_236844_b_(), func_236848_d_()).apply(var0, OЬ::new));
   }

   @Override
   public String toString() {
      return "LegacySingle[" + this.field_236839_c_ + "]";
   }

   @Override
   public Дй getType() {
      return Дй.field_236849_e_;
   }

   protected OЬ(Either var1, Supplier var2, _诶 var3) {
      super(var1, var2, var3);
   }
}
