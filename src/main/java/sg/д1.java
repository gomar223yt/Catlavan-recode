package sg;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;

class д1 implements Encoder, Decoder, Codec {
   ToIntFunction val$elementSupplier;
   IntFunction val$selectorFunction;
   Function val$namingFunction;

   public DataResult encode(НO var1, DynamicOps var2, Object var3) {
      return var2.compressMaps()
         ? var2.mergeToPrimitive(var3, var2.createInt(this.val$elementSupplier.applyAsInt(var1)))
         : var2.mergeToPrimitive(var3, var2.createString(var1.getString()));
   }

   д1(ToIntFunction var1, IntFunction var2, Function var3) {
      this.val$elementSupplier = var1;
      this.val$selectorFunction = var2;
      this.val$namingFunction = var3;
      super();
   }

   public DataResult decode(DynamicOps var1, Object var2) {
      return var1.compressMaps()
         ? var1.getNumberValue(var2)
            .flatMap(
               var1x -> Optional.ofNullable((НO)var0.apply(var1x.intValue()))
                     .<DataResult>map(DataResult::success)
                     .orElseGet(() -> DataResult.error("Unknown element id: " + var1x))
            )
            .map(var1x -> Pair.of(var1x, var1.empty()))
         : var1.getStringValue(var2)
            .flatMap(
               var1x -> Optional.ofNullable((НO)var0.apply(var1x))
                     .<DataResult>map(DataResult::success)
                     .orElseGet(() -> DataResult.error("Unknown element name: " + var1x))
            )
            .map(var1x -> Pair.of(var1x, var1.empty()));
   }

   @Override
   public String toString() {
      return "StringRepresentable[" + this.val$elementSupplier + "]";
   }
}
