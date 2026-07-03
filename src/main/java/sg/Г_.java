package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Г_ extends СГ implements BiFunction {
   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(false, 7з.BLOCK_NAME, () -> DSL.constType(func_233457_a_()));
   }

   public Г_(int var1, Schema var2) {
      super(var1, var2);
   }
}
