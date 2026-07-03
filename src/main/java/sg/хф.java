package sg;

import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.UUID;
import java.util.function.Function;

public final class хф implements Function {
   Codec CODEC;

   public static void ъВВ() {
      CODEC = Codec.INT_STREAM.comapFlatMap(var0 -> 诶У.validateIntStreamSize(var0, 4).map(хф::decodeUUID), var0 -> Arrays.stream(encodeUUID(var0)));
   }

   private static int[] encodeBits(long var0, long var2) {
      return new int[]{(int)(var0 >> 32), (int)var0, (int)(var2 >> 32), (int)var2};
   }

   public static int[] encodeUUID(UUID var0) {
      long var1 = var0.getMostSignificantBits();
      long var3 = var0.getLeastSignificantBits();
      return encodeBits(var1, var3);
   }

   public static UUID decodeUUID(int[] var0) {
      return new UUID((long)var0[0] << 32 | (long)var0[1] & 4294967295L, (long)var0[2] << 32 | (long)var0[3] & 4294967295L);
   }
}
