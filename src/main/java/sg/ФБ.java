package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class ФБ extends сБ implements Function {
   float integrity;
   Codec field_237077_a_;

   public static void КЩ() {
      field_237077_a_ = Codec.FLOAT.fieldOf("integrity").orElse(1.0F).xmap(ФБ::new, var0 -> var0.integrity).codec();
   }

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      Random var7 = var6.getRandom(var5.pos);
      return !(this.integrity >= 1.0F) && !(var7.nextFloat() <= this.integrity) ? null : var5;
   }

   @Override
   protected ИФ getType() {
      return ИФ.BLOCK_ROT;
   }

   public ФБ(float var1) {
      this.integrity = var1;
   }
}
