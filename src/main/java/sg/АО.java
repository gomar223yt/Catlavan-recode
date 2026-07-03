package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class АО extends СГ implements BiFunction {
   public АО(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      var2.remove("minecraft:flower_pot");
      var2.remove("minecraft:noteblock");
      return var2;
   }
}
