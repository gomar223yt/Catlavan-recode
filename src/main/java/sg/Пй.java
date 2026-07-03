package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class Пй extends нЧ implements Function {
   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, уЭ var5) {
      int var6 = var3.nextInt(var5.features.size());
      ьу var7 = (ьу)((Supplier)var5.features.get(var6)).get();
      return var7.func_242765_a(var1, var2, var3, var4);
   }

   public Пй(Codec var1) {
      super(var1);
   }
}
