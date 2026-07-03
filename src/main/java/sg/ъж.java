package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class ъж extends СГ implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.put("minecraft:cod", (Supplier)var2.remove("minecraft:cod_mob"));
      var2.put("minecraft:salmon", (Supplier)var2.remove("minecraft:salmon_mob"));
      return var2;
   }

   public ъж(int var1, Schema var2) {
      super(var1, var2);
   }
}
