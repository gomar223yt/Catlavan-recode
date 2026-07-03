package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class 衣М extends аЪ implements Function {
   public Stream getPositions(Random var1, 45 var2, цМ var3) {
      int var4 = var1.nextInt(8) + 4 + var3.getX();
      int var5 = var1.nextInt(8) + 4 + var3.getZ();
      return Stream.of(new цМ(var4, var3.getY(), var5));
   }

   public 衣М(Codec var1) {
      super(var1);
   }
}
