package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class Бэ implements Function {
   int minDelay;
   int maxDelay;
   boolean replaceCurrentMusic;
   Codec CODEC;
   бВ soundEvent;

   public int getMaxDelay() {
      return this.maxDelay;
   }

   public int getMinDelay() {
      return this.minDelay;
   }

   public boolean shouldReplaceCurrentMusic() {
      return this.replaceCurrentMusic;
   }

   public static void фO() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  бВ.CODEC.fieldOf("sound").forGetter(var0x -> var0x.soundEvent),
                  Codec.INT.fieldOf("min_delay").forGetter(var0x -> var0x.minDelay),
                  Codec.INT.fieldOf("max_delay").forGetter(var0x -> var0x.maxDelay),
                  Codec.BOOL.fieldOf("replace_current_music").forGetter(var0x -> var0x.replaceCurrentMusic)
               )
               .apply(var0, Бэ::new)
      );
   }

   public бВ getSoundEvent() {
      return this.soundEvent;
   }

   public Бэ(бВ var1, int var2, int var3, boolean var4) {
      this.soundEvent = var1;
      this.minDelay = var2;
      this.maxDelay = var3;
      this.replaceCurrentMusic = var4;
   }
}
