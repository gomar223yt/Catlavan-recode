package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class д6$ф extends цВ$西 implements Function {
   int minCount;
   1Х type;
   Codec CODEC;
   int maxCount;
   int itemWeight;

   public static void _83/* $VF was: 883*/() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  2У.ENTITY_TYPE.fieldOf("type").forGetter(var0x -> var0x.type),
                  Codec.INT.fieldOf("weight").forGetter(var0x -> var0x.itemWeight),
                  Codec.INT.fieldOf("minCount").forGetter(var0x -> var0x.minCount),
                  Codec.INT.fieldOf("maxCount").forGetter(var0x -> var0x.maxCount)
               )
               .apply(var0, д6$ф::new)
      );
   }

   @Override
   public String toString() {
      return 1Х.getKey(this.type) + "*(" + this.minCount + "-" + this.maxCount + "):" + this.itemWeight;
   }

   public д6$ф(1Х var1, int var2, int var3, int var4) {
      super(var2);
      this.type = var1.getClassification() == вЦ.MISC ? 1Х.PIG : var1;
      this.minCount = var3;
      this.maxCount = var4;
   }
}
