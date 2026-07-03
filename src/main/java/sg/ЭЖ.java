package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class ЭЖ extends я9 implements Supplier {
   йщ[] RARE_FLOWERS;
   static йщ[] COMMON_FLOWERS;
   static ЭЖ PROVIDER;
   Codec CODEC;

   @Override
   protected Б8 getProviderType() {
      return Б8.PLAIN_FLOWER_PROVIDER;
   }

   @Override
   public йщ getBlockState(Random var1, цМ var2) {
      double var3 = 1У.INFO_NOISE.noiseAt((double)var2.getX() / 200.0, (double)var2.getZ() / 200.0, false);
      if (var3 < -0.8) {
         return (йщ)诶У.getRandomObject(RARE_FLOWERS, var1);
      } else {
         return var1.nextInt(3) > 0 ? (йщ)诶У.getRandomObject(COMMON_FLOWERS, var1) : Рщ.DANDELION.getDefaultState();
      }
   }

   public static void 诶з() {
      PROVIDER = new ЭЖ();
      RARE_FLOWERS = new йщ[]{
         Рщ.ORANGE_TULIP.getDefaultState(), Рщ.RED_TULIP.getDefaultState(), Рщ.PINK_TULIP.getDefaultState(), Рщ.WHITE_TULIP.getDefaultState()
      };
      COMMON_FLOWERS = new йщ[]{
         Рщ.POPPY.getDefaultState(), Рщ.AZURE_BLUET.getDefaultState(), Рщ.OXEYE_DAISY.getDefaultState(), Рщ.CORNFLOWER.getDefaultState()
      };
      CODEC = Codec.unit(() -> PROVIDER);
   }
}
