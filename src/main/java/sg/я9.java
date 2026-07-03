package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public abstract class я9 implements Function {
   Codec CODEC;

   protected abstract Б8 getProviderType();

   public abstract йщ getBlockState(Random var1, цМ var2);

   public static void уЭ() {
      CODEC = 2У.BLOCK_STATE_PROVIDER_TYPE.dispatch(я9::getProviderType, Б8::getCodec);
   }
}
