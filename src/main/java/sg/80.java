package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class 80 extends я9 implements Function {
   йщ state;
   Codec CODEC;

   public _0/* $VF was: 80*/(йщ var1) {
      this.state = var1;
   }

   public static void ХЛ() {
      CODEC = йщ.CODEC.fieldOf("state").xmap(80::new, var0 -> var0.state).codec();
   }

   @Override
   protected Б8 getProviderType() {
      return Б8.SIMPLE_STATE_PROVIDER;
   }

   @Override
   public йщ getBlockState(Random var1, цМ var2) {
      return this.state;
   }
}
