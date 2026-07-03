package sg;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import java.util.List;
import java.util.function.Supplier;

public final class Ял implements Encoder, Decoder, Codec {
   мд registryKey;
   Codec registryCodec;
   boolean allowInlineDefinitions;

   public static Ял create(мд var0, Codec var1) {
      return create(var0, var1, true);
   }

   public DataResult encode(Supplier var1, DynamicOps var2, Object var3) {
      return var2 instanceof МТ ? ((МТ)var2).encode(var1.get(), var3, this.registryKey, this.registryCodec) : this.registryCodec.encode(var1.get(), var2, var3);
   }

   public DataResult decode(DynamicOps var1, Object var2) {
      return var1 instanceof ВК
         ? ((ВК)var1).decode(var2, this.registryKey, this.registryCodec, this.allowInlineDefinitions)
         : this.registryCodec.decode(var1, var2).map(var0 -> var0.mapFirst(var0x -> () -> var0x));
   }

   @Override
   public String toString() {
      return "RegistryFileCodec[" + this.registryKey + " " + this.registryCodec + "]";
   }

   private Ял(мд var1, Codec var2, boolean var3) {
      this.registryKey = var1;
      this.registryCodec = var2;
      this.allowInlineDefinitions = var3;
   }

   public static Codec getValueCodecs(мд var0, Codec var1) {
      return Codec.either(create(var0, var1, false).listOf(), var1.xmap(var0x -> () -> var0x, Supplier::get).listOf())
         .xmap(var0x -> (List)var0x.map(var0xx -> var0xx, var0xx -> var0xx), Either::left);
   }

   private static Ял create(мд var0, Codec var1, boolean var2) {
      return new Ял(var0, var1, var2);
   }
}
