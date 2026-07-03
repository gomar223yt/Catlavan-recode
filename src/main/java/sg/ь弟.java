package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class ь弟 extends СГ implements BiFunction {
   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      var1.register(var2, "minecraft:piston", var1x -> DSL.optionalFields("blockState", 7з.BLOCK_STATE.in(var1)));
      return var2;
   }

   public ь弟(int var1, Schema var2) {
      super(var1, var2);
   }
}
