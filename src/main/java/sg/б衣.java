package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;

public class б衣 extends 7Ц implements Function {
   Codec CODEC;
   int extraSize;
   int minSize;

   public static void с6() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("min_size").forGetter(var0x -> var0x.minSize), Codec.INT.fieldOf("extra_size").forGetter(var0x -> var0x.extraSize)
               )
               .apply(var0, б衣::new)
      );
   }

   public б衣(int var1, int var2) {
      this.minSize = var1;
      this.extraSize = var2;
   }

   @Override
   protected ль getBlockPlacerType() {
      return ль.COLUMN;
   }

   @Override
   public void place(西Б var1, цМ var2, йщ var3, Random var4) {
      цМ$Л var5 = var2.toMutable();
      int var6 = this.minSize + var4.nextInt(var4.nextInt(this.extraSize + 1) + 1);

      for (int var7 = 0; var7 < var6; var7++) {
         var1.setBlockState(var5, var3, 2);
         var5.move(弟l.UP);
      }
   }
}
