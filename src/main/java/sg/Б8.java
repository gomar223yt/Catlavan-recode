package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class Б8 implements Supplier {
   Codec codec;
   Б8 SIMPLE_STATE_PROVIDER;
   Б8 WEIGHTED_STATE_PROVIDER;
   Б8 PLAIN_FLOWER_PROVIDER;
   Б8 FOREST_FLOWER_PROVIDER;
   Б8 AXIS_ROTATING_STATE_PROVIDER;

   public Codec getCodec() {
      return this.codec;
   }

   private static Б8 register(String var0, Codec var1) {
      return (Б8)2У.register(2У.BLOCK_STATE_PROVIDER_TYPE, var0, new Б8(var1));
   }

   private Б8(Codec var1) {
      this.codec = var1;
   }

   public static void ЕЦ() {
      SIMPLE_STATE_PROVIDER = register("simple_state_provider", 80.CODEC);
      WEIGHTED_STATE_PROVIDER = register("weighted_state_provider", эС.CODEC);
      PLAIN_FLOWER_PROVIDER = register("plain_flower_provider", ЭЖ.CODEC);
      FOREST_FLOWER_PROVIDER = register("forest_flower_provider", яя.CODEC);
      AXIS_ROTATING_STATE_PROVIDER = register("rotated_block_provider", Къ.CODEC);
   }
}
