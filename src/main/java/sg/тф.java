package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

public class тф extends 2_ implements BiFunction {
   Map field_219829_a;

   public тф(Schema var1, boolean var2) {
      super("EntityRavagerRenameFix", var1, var2);
   }

   public static void Ъьй() {
      field_219829_a = ImmutableMap.builder().put("minecraft:illager_beast_spawn_egg", "minecraft:ravager_spawn_egg").build();
   }

   @Override
   protected String rename(String var1) {
      return Objects.equals("minecraft:illager_beast", var1) ? "minecraft:ravager" : var1;
   }
}
