package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class 6С extends 7Ц implements Supplier {
   static 6С PLACER;
   Codec CODEC;

   @Override
   protected ль getBlockPlacerType() {
      return ль.SIMPLE_BLOCK;
   }

   public static void 西2() {
      PLACER = new 6С();
      CODEC = Codec.unit(() -> PLACER);
   }

   @Override
   public void place(西Б var1, цМ var2, йщ var3, Random var4) {
      var1.setBlockState(var2, var3, 2);
   }
}
