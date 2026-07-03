package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

public class л extends DataFix implements BiFunction {
   Map field_219825_a;

   public л(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public static void _д/* $VF was: 7д*/() {
      field_219825_a = ImmutableMap.builder()
         .put("structure_references", "empty")
         .put("biomes", "empty")
         .put("base", "surface")
         .put("carved", "carvers")
         .put("liquid_carved", "liquid_carvers")
         .put("decorated", "features")
         .put("lighted", "light")
         .put("mobs_spawned", "spawn")
         .put("finalized", "heightmaps")
         .put("fullchunk", "full")
         .build();
   }

   protected TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.CHUNK);
      Type var2 = var1.findFieldType("Level");
      OpticFinder var3 = DSL.fieldFinder("Level", var2);
      return this.fixTypeEverywhereTyped("ChunkStatusFix2", var1, this.getOutputSchema().getType(7з.CHUNK), var1x -> var1x.updateTyped(var3, var0x -> {
            Dynamic var1xx = (Dynamic)var0x.get(DSL.remainderFinder());
            String var2x = var1xx.get("Status").asString("empty");
            String var3x = field_219825_a.getOrDefault(var2x, "empty");
            return Objects.equals(var2x, var3x) ? var0x : var0x.set(DSL.remainderFinder(), var1xx.set("Status", var1xx.createString(var3x)));
         }));
   }
}
