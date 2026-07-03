package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Random;
import java.util.stream.Stream;

public class хз extends аЪ {
   public хз(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, аэ var2, цМ var3) {
      ArrayList var4 = Lists.newArrayList();

      for (int var5 = 0; var5 < var1.nextInt(var1.nextInt(var2.func_242799_a().func_242259_a(var1)) + 1) + 1; var5++) {
         int var6 = var1.nextInt(16) + var3.getX();
         int var7 = var1.nextInt(16) + var3.getZ();
         int var8 = var1.nextInt(120) + 4;
         var4.add(new цМ(var6, var8, var7));
      }

      return var4.stream();
   }
}
