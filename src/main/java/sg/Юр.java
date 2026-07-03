package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

public class Юр extends 2_ implements BiFunction {
   Map field_207461_a;

   public Юр(Schema var1, boolean var2) {
      super("EntityPufferfishRenameFix", var1, var2);
   }

   @Override
   protected String rename(String var1) {
      return Objects.equals("minecraft:puffer_fish", var1) ? "minecraft:pufferfish" : var1;
   }

   public static void ЭХ() {
      field_207461_a = ImmutableMap.builder().put("minecraft:puffer_fish_spawn_egg", "minecraft:pufferfish_spawn_egg").build();
   }
}
