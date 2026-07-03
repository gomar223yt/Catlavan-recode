package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class жХ extends СГ implements BiFunction {
   protected static void func_233467_a_(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public жХ(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.remove("minecraft:zombie_pigman");
      func_233467_a_(var1, var2, "minecraft:zombified_piglin");
      return var2;
   }
}
