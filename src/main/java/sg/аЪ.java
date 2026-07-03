package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public abstract class аЪ extends ыу implements МЖ {
   protected abstract Stream getPositions(Random var1, ЙO var2, цМ var3);

   @Override
   public final Stream func_241857_a(9Б var1, Random var2, ЙO var3, цМ var4) {
      return this.getPositions(var2, var3, var4);
   }

   public аЪ(Codec var1) {
      super(var1);
   }
}
