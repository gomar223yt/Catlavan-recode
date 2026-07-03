package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class М_ extends Schema implements BiFunction {
   public М_(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.remove("TippedArrow");
      return var2;
   }
}
