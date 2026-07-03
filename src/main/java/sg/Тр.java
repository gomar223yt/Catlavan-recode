package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Map;
import java.util.function.BiFunction;

public class Тр extends СГ implements BiFunction {
   protected static TypeTemplate func_219884_a(Schema var0) {
      return DSL.optionalFields("ArmorItems", DSL.list(7з.ITEM_STACK.in(var0)), "HandItems", DSL.list(7з.ITEM_STACK.in(var0)));
   }

   protected static void func_219883_a(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> func_219884_a(var0));
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.remove("minecraft:illager_beast");
      func_219883_a(var1, var2, "minecraft:ravager");
      return var2;
   }

   public Тр(int var1, Schema var2) {
      super(var1, var2);
   }
}
