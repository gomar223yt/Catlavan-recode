package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class l弟 extends аЪ implements Function {
   public l弟(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, 45 var2, цМ var3) {
      Stream var4 = Stream.empty();
      if (var1.nextInt(14) == 0) {
         var4 = Stream.concat(var4, Stream.of(var3.add(var1.nextInt(16), 55 + var1.nextInt(16), var1.nextInt(16))));
         if (var1.nextInt(4) == 0) {
            var4 = Stream.concat(var4, Stream.of(var3.add(var1.nextInt(16), 55 + var1.nextInt(16), var1.nextInt(16))));
         }

         return var4;
      } else {
         return Stream.empty();
      }
   }
}
