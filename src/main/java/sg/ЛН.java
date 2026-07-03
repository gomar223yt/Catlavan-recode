package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class ЛН extends СГ implements BiFunction {
   public ЛН(int var1, Schema var2) {
      super(var1, var2);
   }

   protected static void func_219886_a(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0))));
   }

   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      func_219886_a(var1, var2, "minecraft:campfire");
      return var2;
   }
}
