package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class ФЖ extends Гь implements Supplier {
   public ФЖ(Codec var1) {
      super(var1);
   }

   @Override
   public Гь$西 getStartFactory() {
      return Яс::new;
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, фО var10) {
      var5.setLargeFeatureSeedWithSalt(var3, var6, var7, 10387320);
      return var5.nextFloat() < var10.probability;
   }
}
