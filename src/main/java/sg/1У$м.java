package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class 1У$м implements Function {
   Codec CODEC;
   float temperature;
   float humidity;
   float altitude;
   float weirdness;
   float offset;

   public static void Хж() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.floatRange(-2.0F, 2.0F).fieldOf("temperature").forGetter(var0x -> var0x.temperature),
                  Codec.floatRange(-2.0F, 2.0F).fieldOf("humidity").forGetter(var0x -> var0x.humidity),
                  Codec.floatRange(-2.0F, 2.0F).fieldOf("altitude").forGetter(var0x -> var0x.altitude),
                  Codec.floatRange(-2.0F, 2.0F).fieldOf("weirdness").forGetter(var0x -> var0x.weirdness),
                  Codec.floatRange(0.0F, 1.0F).fieldOf("offset").forGetter(var0x -> var0x.offset)
               )
               .apply(var0, 1У$м::new)
      );
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         1У$м var2 = (1У$м)var1;
         if (Float.compare(var2.temperature, this.temperature) != 0) {
            return false;
         } else if (Float.compare(var2.humidity, this.humidity) != 0) {
            return false;
         } else {
            return Float.compare(var2.altitude, this.altitude) != 0 ? false : Float.compare(var2.weirdness, this.weirdness) == 0;
         }
      } else {
         return false;
      }
   }

   public float getAttributeDifference(1У$м var1) {
      return (this.temperature - var1.temperature) * (this.temperature - var1.temperature)
         + (this.humidity - var1.humidity) * (this.humidity - var1.humidity)
         + (this.altitude - var1.altitude) * (this.altitude - var1.altitude)
         + (this.weirdness - var1.weirdness) * (this.weirdness - var1.weirdness)
         + (this.offset - var1.offset) * (this.offset - var1.offset);
   }

   public _У$м/* $VF was: 1У$м*/(float var1, float var2, float var3, float var4, float var5) {
      this.temperature = var1;
      this.humidity = var2;
      this.altitude = var3;
      this.weirdness = var4;
      this.offset = var5;
   }

   @Override
   public int hashCode() {
      int var1 = this.temperature != 0.0F ? Float.floatToIntBits(this.temperature) : 0;
      var1 = 31 * var1 + (this.humidity != 0.0F ? Float.floatToIntBits(this.humidity) : 0);
      var1 = 31 * var1 + (this.altitude != 0.0F ? Float.floatToIntBits(this.altitude) : 0);
      return 31 * var1 + (this.weirdness != 0.0F ? Float.floatToIntBits(this.weirdness) : 0);
   }
}
