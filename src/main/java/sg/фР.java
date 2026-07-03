package sg;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Lifecycle;

public final class фР implements Encoder, Decoder, Codec {
   Codec registryCodec;
   мд registryKey;
   Codec rawCodec;

   private фР(мд var1, Lifecycle var2, Codec var3) {
      this.registryCodec = 弟Ш.getUnboundedRegistryCodec(var1, var2, var3);
      this.registryKey = var1;
      this.rawCodec = var3;
   }

   public DataResult decode(DynamicOps var1, Object var2) {
      DataResult var3 = this.registryCodec.decode(var1, var2);
      return var1 instanceof ВК
         ? var3.flatMap(var2x -> ((ВК)var1).decode((弟Ш)var2x.getFirst(), this.registryKey, this.rawCodec).map(var1xx -> Pair.of(var1xx, var2x.getSecond())))
         : var3;
   }

   public DataResult encode(弟Ш var1, DynamicOps var2, Object var3) {
      return this.registryCodec.encode(var1, var2, var3);
   }

   @Override
   public String toString() {
      return "RegistryDataPackCodec[" + this.registryCodec + " " + this.registryKey + " " + this.rawCodec + "]";
   }

   public static фР create(мд var0, Lifecycle var1, Codec var2) {
      return new фР(var0, var1, var2);
   }
}
