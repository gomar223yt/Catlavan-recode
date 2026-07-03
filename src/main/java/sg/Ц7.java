package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Ц7 extends СГ implements BiFunction {
   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      var1.register(var2, "minecraft:trapped_chest", () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1))));
      return var2;
   }

   public Ц7(int var1, Schema var2) {
      super(var1, var2);
   }
}
