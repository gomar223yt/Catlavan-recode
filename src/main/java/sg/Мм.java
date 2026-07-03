package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class Мм extends б implements МЖ {
   @Override
   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, лш var5) {
      return !var1.getFluidState(var4).isTagged(оI.WATER) ? false : super.func_241855_a(var1, var2, var3, var4, var5);
   }

   public Мм(Codec var1) {
      super(var1);
   }
}
