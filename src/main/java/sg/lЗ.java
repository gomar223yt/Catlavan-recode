package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class lЗ extends Schema implements BiFunction {
   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         true,
         7з.UNTAGGED_SPAWNER,
         () -> DSL.optionalFields("SpawnPotentials", DSL.list(DSL.fields("Entity", 7з.ENTITY_TYPE.in(var1))), "SpawnData", 7з.ENTITY_TYPE.in(var1))
      );
   }

   public lЗ(int var1, Schema var2) {
      super(var1, var2);
   }
}
