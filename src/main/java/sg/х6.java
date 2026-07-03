package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class х6 extends Schema implements BiFunction {
   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         false,
         7з.PLAYER,
         () -> DSL.optionalFields(
               "RootVehicle",
               DSL.optionalFields("Entity", 7з.ENTITY_TYPE.in(var1)),
               "Inventory",
               DSL.list(7з.ITEM_STACK.in(var1)),
               "EnderItems",
               DSL.list(7з.ITEM_STACK.in(var1))
            )
      );
      var1.registerType(true, 7з.ENTITY_TYPE, () -> DSL.optionalFields("Passengers", DSL.list(7з.ENTITY_TYPE.in(var1)), 7з.ENTITY.in(var1)));
   }

   public х6(int var1, Schema var2) {
      super(var1, var2);
   }
}
