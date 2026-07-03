package sg;

import com.mojang.serialization.Compressable;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.MapEncoder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.util.stream.Stream;

public final class ьЗ extends MapCodec implements Keyable, Compressable, MapDecoder, MapEncoder {
   мд registryKey;

   private ьЗ(мд var1) {
      this.registryKey = var1;
   }

   public String toString() {
      return "RegistryLookupCodec[" + this.registryKey + "]";
   }

   public RecordBuilder encode(2У var1, DynamicOps var2, RecordBuilder var3) {
      return var3;
   }

   public static ьЗ getLookUpCodec(мд var0) {
      return new ьЗ(var0);
   }

   public Stream keys(DynamicOps var1) {
      return Stream.empty();
   }

   public DataResult decode(DynamicOps var1, MapLike var2) {
      return var1 instanceof ВК ? ((ВК)var1).getRegistryByKey(this.registryKey) : DataResult.error("Not a registry ops");
   }
}
