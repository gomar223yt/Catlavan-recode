package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

class 1У$Л implements Function {
   1У$Й precipitation;
   1У$Б temperatureModifier;
   float temperature;
   float downfall;
   MapCodec CODEC;

   private _У$Л/* $VF was: 1У$Л*/(1У$Й var1, float var2, 1У$Б var3, float var4) {
      this.precipitation = var1;
      this.temperature = var2;
      this.temperatureModifier = var3;
      this.downfall = var4;
   }

   public static void O8() {
      CODEC = RecordCodecBuilder.mapCodec(
         var0 -> var0.group(
                  1У$Й.CODEC.fieldOf("precipitation").forGetter(var0x -> var0x.precipitation),
                  Codec.FLOAT.fieldOf("temperature").forGetter(var0x -> var0x.temperature),
                  1У$Б.CODEC.optionalFieldOf("temperature_modifier", 1У$Б.NONE).forGetter(var0x -> var0x.temperatureModifier),
                  Codec.FLOAT.fieldOf("downfall").forGetter(var0x -> var0x.downfall)
               )
               .apply(var0, 1У$Л::new)
      );
   }
}
