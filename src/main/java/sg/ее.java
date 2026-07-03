package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class ее extends СГ implements BiFunction {
   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      registerInventory(var1, var2, "minecraft:shulker_box");
      return var2;
   }

   public ее(int var1, Schema var2) {
      super(var1, var2);
   }

   protected static void registerInventory(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0))));
   }
}
