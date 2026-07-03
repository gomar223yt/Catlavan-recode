package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class 衣Г implements Function {
   int tickDelay;
   Codec CODEC;
   衣Г DEFAULT_CAVE;
   бВ sound;
   int searchRadius;
   double offset;

   public static void бС() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  бВ.CODEC.fieldOf("sound").forGetter(var0x -> var0x.sound),
                  Codec.INT.fieldOf("tick_delay").forGetter(var0x -> var0x.tickDelay),
                  Codec.INT.fieldOf("block_search_extent").forGetter(var0x -> var0x.searchRadius),
                  Codec.DOUBLE.fieldOf("offset").forGetter(var0x -> var0x.offset)
               )
               .apply(var0, 衣Г::new)
      );
      DEFAULT_CAVE = new 衣Г(фы.AMBIENT_CAVE, 6000, 8, 2.0);
   }

   public 衣Г(бВ var1, int var2, int var3, double var4) {
      this.sound = var1;
      this.tickDelay = var2;
      this.searchRadius = var3;
      this.offset = var4;
   }

   public бВ getSound() {
      return this.sound;
   }

   public double getOffset() {
      return this.offset;
   }

   public int getTickDelay() {
      return this.tickDelay;
   }

   public int getSearchRadius() {
      return this.searchRadius;
   }
}
