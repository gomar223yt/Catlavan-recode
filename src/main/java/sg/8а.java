package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class 8а extends СГ implements BiFunction {
   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      var1.registerSimple(var2, "minecraft:conduit");
      return var2;
   }

   public _а/* $VF was: 8а*/(int var1, Schema var2) {
      super(var1, var2);
   }
}
