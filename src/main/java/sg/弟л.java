package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class 弟л extends СГ implements BiFunction {
   protected static void func_219878_a(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      func_219878_a(var1, var2, "minecraft:illager_beast");
      return var2;
   }

   public 弟л(int var1, Schema var2) {
      super(var1, var2);
   }
}
