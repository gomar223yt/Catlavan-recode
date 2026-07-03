package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public interface еъ extends ToIntFunction {
   List getAllElements();

   static Codec getTagCodec(Supplier var0) {
      return до.CODEC
         .flatXmap(
            var1 -> Optional.ofNullable(((Яе)var0.get()).get(var1))
                  .<DataResult>map(DataResult::success)
                  .orElseGet(() -> DataResult.error("Unknown tag: " + var1)),
            var1 -> Optional.ofNullable(((Яе)var0.get()).getDirectIdFromTag(var1))
                  .<DataResult>map(DataResult::success)
                  .orElseGet(() -> DataResult.error("Unknown tag: " + var1))
         );
   }

   static еъ getTagOf(Set var0) {
      return дМ.getTagFromContents(var0);
   }

   default Object getRandomElement(Random var1) {
      List var2 = this.getAllElements();
      return var2.get(var1.nextInt(var2.size()));
   }

   boolean contains(Object var1);
}
