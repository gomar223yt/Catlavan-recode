package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.function.BiFunction;

public class 弟Й extends Г弟 implements BiFunction {
   public 弟Й(Schema var1) {
      super(var1, false);
   }

   @Override
   protected String func_225501_a_(String var1) {
      return var1.equals("minecraft:bee_hive") ? "minecraft:beehive" : var1;
   }
}
