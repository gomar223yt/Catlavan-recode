package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

final class п1$西 implements Supplier {
   Codec registryCodec;
   Codec packetCodec;
   мд registryKey;

   public Codec getRegistryCodec() {
      return this.registryCodec;
   }

   public boolean hasPacketCodec() {
      return this.packetCodec != null;
   }

   public Codec getPacketCodec() {
      return this.packetCodec;
   }

   public мд getRegistryKey() {
      return this.registryKey;
   }

   public п1$西(мд var1, Codec var2, Codec var3) {
      this.registryKey = var1;
      this.registryCodec = var2;
      this.packetCodec = var3;
   }
}
