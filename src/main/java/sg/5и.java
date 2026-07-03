package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class 5и extends СГ implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.put("minecraft:pufferfish", (Supplier)var2.remove("minecraft:puffer_fish"));
      return var2;
   }

   public _и/* $VF was: 5и*/(int var1, Schema var2) {
      super(var1, var2);
   }
}
