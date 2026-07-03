package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import java.util.Map;
import java.util.function.BiFunction;

public class гщ extends Schema implements BiFunction {
   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         true,
         7з.ITEM_STACK,
         () -> DSL.hook(
               DSL.optionalFields(
                  "id",
                  7з.ITEM_NAME.in(var1),
                  "tag",
                  DSL.optionalFields(
                     "EntityTag",
                     7з.ENTITY_TYPE.in(var1),
                     "BlockEntityTag",
                     7з.BLOCK_ENTITY.in(var1),
                     "CanDestroy",
                     DSL.list(7з.BLOCK_NAME.in(var1)),
                     "CanPlaceOn",
                     DSL.list(7з.BLOCK_NAME.in(var1))
                  )
               ),
               8Ы.field_206691_b,
               HookFunction.IDENTITY
            )
      );
   }

   public гщ(int var1, Schema var2) {
      super(var1, var2);
   }
}
