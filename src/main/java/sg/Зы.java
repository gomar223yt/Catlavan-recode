package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class Зы extends 7Ц implements Supplier {
   static Зы PLACER;
   Codec CODEC;

   @Override
   public void place(西Б var1, цМ var2, йщ var3, Random var4) {
      ((Юх)var3.getBlock()).placeAt(var1, var2, 2);
   }

   @Override
   protected ль getBlockPlacerType() {
      return ль.DOUBLE_PLANT;
   }

   public static void Ку() {
      PLACER = new Зы();
      CODEC = Codec.unit(() -> PLACER);
   }
}
