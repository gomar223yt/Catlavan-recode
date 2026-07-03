package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class в诶 extends СГ implements BiFunction {
   public в诶(int var1, Schema var2) {
      super(var1, var2);
   }

   protected static void func_219873_a(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      func_219873_a(var1, var2, "minecraft:panda");
      var1.register(var2, "minecraft:pillager", var1x -> DSL.optionalFields("Inventory", DSL.list(7з.ITEM_STACK.in(var1)), Еп.equipment(var1)));
      return var2;
   }
}
