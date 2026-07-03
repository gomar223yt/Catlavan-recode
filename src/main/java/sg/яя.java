package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class яя extends я9 implements Supplier {
   йщ[] STATES;
   static яя PROVIDER;
   Codec CODEC;

   public static void _Ы/* $VF was: 3Ы*/() {
      STATES = new йщ[]{
         Рщ.DANDELION.getDefaultState(),
         Рщ.POPPY.getDefaultState(),
         Рщ.ALLIUM.getDefaultState(),
         Рщ.AZURE_BLUET.getDefaultState(),
         Рщ.RED_TULIP.getDefaultState(),
         Рщ.ORANGE_TULIP.getDefaultState(),
         Рщ.WHITE_TULIP.getDefaultState(),
         Рщ.PINK_TULIP.getDefaultState(),
         Рщ.OXEYE_DAISY.getDefaultState(),
         Рщ.CORNFLOWER.getDefaultState(),
         Рщ.LILY_OF_THE_VALLEY.getDefaultState()
      };
      PROVIDER = new яя();
      CODEC = Codec.unit(() -> PROVIDER);
   }

   @Override
   public йщ getBlockState(Random var1, цМ var2) {
      double var3 = УХ.clamp((1.0 + 1У.INFO_NOISE.noiseAt((double)var2.getX() / 48.0, (double)var2.getZ() / 48.0, false)) / 2.0, 0.0, 0.9999);
      return STATES[(int)(var3 * (double)STATES.length)];
   }

   @Override
   protected Б8 getProviderType() {
      return Б8.FOREST_FLOWER_PROVIDER;
   }
}
