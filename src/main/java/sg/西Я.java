package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class 西Я extends СГ implements BiFunction {
   public 西Я(int var1, Schema var2) {
      super(var1, var2);
   }

   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         false,
         7з.STRUCTURE_FEATURE,
         () -> DSL.optionalFields(
               "Children",
               DSL.list(
                  DSL.optionalFields("CA", 7з.BLOCK_STATE.in(var1), "CB", 7з.BLOCK_STATE.in(var1), "CC", 7з.BLOCK_STATE.in(var1), "CD", 7з.BLOCK_STATE.in(var1))
               )
            )
      );
   }
}
