package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class 4ж extends аЪ {
   public _ж/* $VF was: 4ж*/(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, 45 var2, цМ var3) {
      int var4 = 3 + var1.nextInt(6);
      return IntStream.range(0, var4).mapToObj(var2x -> {
         int var3x = var1.nextInt(16) + var3.getX();
         int var4x = var1.nextInt(16) + var3.getZ();
         int var5 = var1.nextInt(28) + 4;
         return new цМ(var3x, var5, var4x);
      });
   }
}
