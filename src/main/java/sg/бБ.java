package sg;

import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class бБ extends ыу {
   public бБ(Codec var1) {
      super(var1);
   }

   public Stream func_241857_a(9Б var1, Random var2, мГ var3, цМ var4) {
      ъС var5 = new ъС(var4);
      BitSet var6 = var1.func_242892_a(var5, var3.step);
      return IntStream.range(0, var6.length()).filter(var3x -> var6.get(var3x) && var2.nextFloat() < var3.probability).mapToObj(var1x -> {
         int var2x = var1x & 15;
         int var3x = var1x >> 4 & 15;
         int var4x = var1x >> 8;
         return new цМ(var5.getXStart() + var2x, var4x, var5.getZStart() + var3x);
      });
   }
}
