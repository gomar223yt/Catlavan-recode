package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class 3О extends Schema implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.remove("Minecart");
      return var2;
   }

   public _О/* $VF was: 3О*/(int var1, Schema var2) {
      super(var1, var2);
   }
}
