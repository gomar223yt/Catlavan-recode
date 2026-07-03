package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Compressable;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.MapEncoder;
import java.util.Collection;

public final class ЭО$ф implements Keyable, Compressable, MapDecoder, MapEncoder {
   Codec brainCodec;
   Collection memoryTypes;
   Collection sensorTypes;

   public ЭО deserialize(Dynamic var1) {
      return this.brainCodec
         .parse(var1)
         .resultOrPartial(ЭО.LOGGER::error)
         .orElseGet(() -> new ЭО(this.memoryTypes, this.sensorTypes, ImmutableList.of(), () -> this.brainCodec));
   }

   private ЭО$ф(Collection var1, Collection var2) {
      this.memoryTypes = var1;
      this.sensorTypes = var2;
      this.brainCodec = ЭО.getBrainCodec(var1, var2);
   }
}
