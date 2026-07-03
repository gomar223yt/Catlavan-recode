package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Keyable;
import java.lang.constant.Constable;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public interface НO extends Constable, Comparable {
   static Codec createEnumCodec(Supplier var0, Function var1) {
      Enum[] var2 = (Enum[])var0.get();
      return createCodec(var0x -> var0x.ordinal(), var1x -> var2[var1x], var1);
   }

   static Keyable createKeyable(НO[] var0) {
      return new г1(var0);
   }

   String getString();

   static Codec createCodec(ToIntFunction var0, IntFunction var1, Function var2) {
      return new д1(var0, var1, var2);
   }
}
