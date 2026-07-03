package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.codecs.PrimitiveCodec;

class 07 implements Encoder, Decoder, Codec, PrimitiveCodec {
   public DataResult read(DynamicOps var1, Object var2) {
      return var1.getStringValue(var2).map(СГ::ensureNamespaced);
   }

   public Object write(DynamicOps var1, String var2) {
      return var1.createString(var2);
   }

   @Override
   public String toString() {
      return "NamespacedString";
   }
}
