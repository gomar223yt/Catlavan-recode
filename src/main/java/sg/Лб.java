package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Лб extends Schema implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      registerEntity(var1, var2, "ElderGuardian");
      return var2;
   }

   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public Лб(int var1, Schema var2) {
      super(var1, var2);
   }
}
