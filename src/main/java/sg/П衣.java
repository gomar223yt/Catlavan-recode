package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.function.Function;

public class П衣 implements Function {
   Object value;
   long timeToLive;

   public Object getValue() {
      return this.value;
   }

   @Override
   public String toString() {
      return this.value.toString() + (this.isForgettable() ? " (ttl: " + this.timeToLive + ")" : "");
   }

   public static П衣 create(Object var0) {
      return new П衣(var0, Long.MAX_VALUE);
   }

   public П衣(Object var1, long var2) {
      this.value = var1;
      this.timeToLive = var2;
   }

   public boolean isForgotten() {
      return this.timeToLive <= 0L;
   }

   public boolean isForgettable() {
      return this.timeToLive != Long.MAX_VALUE;
   }

   public static П衣 create(Object var0, long var1) {
      return new П衣(var0, var1);
   }

   public void tick() {
      if (this.isForgettable()) {
         this.timeToLive--;
      }
   }

   public static Codec createCodec(Codec var0) {
      return RecordCodecBuilder.create(
         var1 -> var1.group(
                  var0.fieldOf("value").forGetter(var0xx -> var0xx.value),
                  Codec.LONG.optionalFieldOf("ttl").forGetter(var0xx -> var0xx.isForgettable() ? Optional.of(var0xx.timeToLive) : Optional.empty())
               )
               .apply(var1, (var0xx, var1x) -> new П衣(var0xx, var1x.orElse(Long.MAX_VALUE)))
      );
   }
}
