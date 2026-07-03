package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class 6т extends СГ implements BiFunction {
   public _т/* $VF was: 6т*/(int var1, Schema var2) {
      super(var1, var2);
   }

   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         false,
         7з.CHUNK,
         () -> DSL.fields(
               "Level",
               DSL.optionalFields(
                  "Entities",
                  DSL.list(7з.ENTITY_TYPE.in(var1)),
                  "TileEntities",
                  DSL.list(7з.BLOCK_ENTITY.in(var1)),
                  "TileTicks",
                  DSL.list(DSL.fields("i", 7з.BLOCK_NAME.in(var1))),
                  "Sections",
                  DSL.list(DSL.optionalFields("Palette", DSL.list(7з.BLOCK_STATE.in(var1))))
               )
            )
      );
   }
}
