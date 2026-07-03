package catlavan.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.codecs.PrimitiveCodec;

public interface PrimitiveCodecInterface extends Encoder, Decoder, Codec, PrimitiveCodec {
   void log();
}
