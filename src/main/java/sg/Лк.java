package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

public class Лк extends DataFix implements BiFunction {
   Map field_233290_a_;

   public Лк(Schema var1, boolean var2) {
      super(var1, var2);
   }

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "jigsaw_rotation_fix", this.getInputSchema().getType(7з.BLOCK_STATE), var0 -> var0.update(DSL.remainderFinder(), Лк::func_233292_a_)
      );
   }

   private static Dynamic func_233292_a_(Dynamic var0) {
      Optional var1 = var0.get("Name").asString().result();
      return var1.equals(Optional.of("minecraft:jigsaw")) ? var0.update("Properties", var0x -> {
         String var1x = var0x.get("facing").asString("north");
         return var0x.remove("facing").set("orientation", var0x.createString(field_233290_a_.getOrDefault(var1x, var1x)));
      }) : var0;
   }

   public static void Гф() {
      field_233290_a_ = ImmutableMap.builder()
         .put("down", "down_south")
         .put("up", "up_north")
         .put("north", "north_up")
         .put("south", "south_up")
         .put("west", "west_up")
         .put("east", "east_up")
         .build();
   }
}
