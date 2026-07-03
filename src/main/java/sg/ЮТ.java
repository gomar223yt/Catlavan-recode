package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class ЮТ extends СГ implements BiFunction {
   public ЮТ(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      func_219880_a(var1, var2, "minecraft:barrel");
      func_219880_a(var1, var2, "minecraft:smoker");
      func_219880_a(var1, var2, "minecraft:blast_furnace");
      var1.register(var2, "minecraft:lectern", var1x -> DSL.optionalFields("Book", 7з.ITEM_STACK.in(var1)));
      var1.registerSimple(var2, "minecraft:bell");
      return var2;
   }

   protected static void func_219880_a(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0))));
   }
}
