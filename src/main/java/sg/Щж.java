package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.Objects;

public class Щж extends 2_ {
   Map field_233242_a_;

   public Щж(Schema var1) {
      super("EntityZombifiedPiglinRenameFix", var1, true);
   }

   @Override
   protected String rename(String var1) {
      return Objects.equals("minecraft:zombie_pigman", var1) ? "minecraft:zombified_piglin" : var1;
   }

   public static void Жф() {
      field_233242_a_ = ImmutableMap.builder().put("minecraft:zombie_pigman_spawn_egg", "minecraft:zombified_piglin_spawn_egg").build();
   }
}
