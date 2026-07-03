package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;

public class йМ extends 2_ {
   Map field_207460_a;
   Map field_209759_b;

   @Override
   protected String rename(String var1) {
      return field_207460_a.getOrDefault(var1, var1);
   }

   public йМ(Schema var1, boolean var2) {
      super("EntityCodSalmonFix", var1, var2);
   }

   public static void _с/* $VF was: 8с*/() {
      field_207460_a = ImmutableMap.builder().put("minecraft:salmon_mob", "minecraft:salmon").put("minecraft:cod_mob", "minecraft:cod").build();
      field_209759_b = ImmutableMap.builder()
         .put("minecraft:salmon_mob_spawn_egg", "minecraft:salmon_spawn_egg")
         .put("minecraft:cod_mob_spawn_egg", "minecraft:cod_spawn_egg")
         .build();
   }
}
