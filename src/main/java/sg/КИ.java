package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public class КИ extends ыу {
   public КИ(Codec var1) {
      super(var1);
   }

   public Stream func_241857_a(9Б var1, Random var2, 45 var3, цМ var4) {
      int var5 = var2.nextInt(var4.getY() + 32);
      return Stream.of(new цМ(var4.getX(), var5, var4.getZ()));
   }
}
