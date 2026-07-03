package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.List;
import java.util.function.Function;

class т1 implements Function {
   int numOctaves;
   DoubleList amplitudes;
   Codec CODEC;

   public т1(int var1, List var2) {
      this.numOctaves = var1;
      this.amplitudes = new DoubleArrayList(var2);
   }

   public DoubleList getAmplitudes() {
      return this.amplitudes;
   }

   public int getNumberOfOctaves() {
      return this.numOctaves;
   }

   public static void е8() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("firstOctave").forGetter(т1::getNumberOfOctaves), Codec.DOUBLE.listOf().fieldOf("amplitudes").forGetter(т1::getAmplitudes)
               )
               .apply(var0, т1::new)
      );
   }
}
