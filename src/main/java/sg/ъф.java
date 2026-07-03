package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class ъф implements Function {
   бВ sound;
   double tickChance;
   Codec CODEC;

   public double getChancePerTick() {
      return this.tickChance;
   }

   public бВ getSound() {
      return this.sound;
   }

   public static void вХ() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(бВ.CODEC.fieldOf("sound").forGetter(var0x -> var0x.sound), Codec.DOUBLE.fieldOf("tick_chance").forGetter(var0x -> var0x.tickChance))
               .apply(var0, ъф::new)
      );
   }

   public ъф(бВ var1, double var2) {
      this.sound = var1;
      this.tickChance = var2;
   }
}
