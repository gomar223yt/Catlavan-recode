package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class Къ extends я9 implements Function {
   Лм block;
   Codec CODEC;

   @Override
   protected Б8 getProviderType() {
      return Б8.AXIS_ROTATING_STATE_PROVIDER;
   }

   public Къ(Лм var1) {
      this.block = var1;
   }

   @Override
   public йщ getBlockState(Random var1, цМ var2) {
      弟l$ы var3 = 弟l$ы.getRandomAxis(var1);
      return (йщ)this.block.getDefaultState().with(ЬВ.AXIS, var3);
   }

   public static void Мл() {
      CODEC = йщ.CODEC.fieldOf("state").xmap(щя$И::getBlock, Лм::getDefaultState).xmap(Къ::new, var0 -> var0.block).codec();
   }
}
