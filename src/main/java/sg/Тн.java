package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public class Тн extends аЪ {
   public Stream getPositions(Random var1, 45 var2, цМ var3) {
      int var4 = var1.nextInt(16) + var3.getX();
      int var5 = var1.nextInt(16) + var3.getZ();
      int var6 = var3.getY();
      return Stream.of(new цМ(var4, var6, var5));
   }

   public Тн(Codec var1) {
      super(var1);
   }
}
