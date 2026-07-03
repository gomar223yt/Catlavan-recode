package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class МН extends Schema implements BiFunction {
   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public МН(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      registerEntity(var1, var2, "WitherSkeleton");
      registerEntity(var1, var2, "Stray");
      return var2;
   }
}
