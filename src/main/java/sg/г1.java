package sg;

import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class г1 implements Keyable {
   НO[] val$serializables;

   г1(НO[] var1) {
      this.val$serializables = var1;
      super();
   }

   public Stream keys(DynamicOps var1) {
      return var1.compressMaps()
         ? IntStream.range(0, this.val$serializables.length).mapToObj(var1::createInt)
         : Arrays.stream(this.val$serializables).map(НO::getString).map(var1::createString);
   }
}
