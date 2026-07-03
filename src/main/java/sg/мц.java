package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Function;

public class мц implements Function {
   List enabled;
   List disabled;
   мц VANILLA_CODEC;
   Codec CODEC;

   public List getEnabled() {
      return this.enabled;
   }

   public мц(List var1, List var2) {
      this.enabled = ImmutableList.copyOf(var1);
      this.disabled = ImmutableList.copyOf(var2);
   }

   public List getDisabled() {
      return this.disabled;
   }

   public static void ч1() {
      VANILLA_CODEC = new мц(ImmutableList.of("vanilla"), ImmutableList.of());
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.STRING.listOf().fieldOf("Enabled").forGetter(var0x -> var0x.enabled),
                  Codec.STRING.listOf().fieldOf("Disabled").forGetter(var0x -> var0x.disabled)
               )
               .apply(var0, мц::new)
      );
   }
}
