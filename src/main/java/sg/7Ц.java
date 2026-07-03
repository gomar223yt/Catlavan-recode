package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public abstract class 7Ц implements Function {
   Codec CODEC;

   public static void ТЙ() {
      CODEC = 2У.BLOCK_PLACER_TYPE.dispatch(7Ц::getBlockPlacerType, ль::getCodec);
   }

   public abstract void place(西Б var1, цМ var2, йщ var3, Random var4);

   protected abstract ль getBlockPlacerType();
}
