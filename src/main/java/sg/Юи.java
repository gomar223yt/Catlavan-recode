package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Юи extends Schema implements BiFunction {
   public Юи(int var1, Schema var2) {
      super(var1, var2);
   }

   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(false, 7з.RECIPE, () -> DSL.constType(СГ.func_233457_a_()));
      var1.registerType(
         false,
         7з.PLAYER,
         () -> DSL.optionalFields(
               "RootVehicle",
               DSL.optionalFields("Entity", 7з.ENTITY_TYPE.in(var1)),
               "Inventory",
               DSL.list(7з.ITEM_STACK.in(var1)),
               "EnderItems",
               DSL.list(7з.ITEM_STACK.in(var1)),
               DSL.optionalFields(
                  "ShoulderEntityLeft",
                  7з.ENTITY_TYPE.in(var1),
                  "ShoulderEntityRight",
                  7з.ENTITY_TYPE.in(var1),
                  "recipeBook",
                  DSL.optionalFields("recipes", DSL.list(7з.RECIPE.in(var1)), "toBeDisplayed", DSL.list(7з.RECIPE.in(var1)))
               )
            )
      );
      var1.registerType(false, 7з.HOTBAR, () -> DSL.compoundList(DSL.list(7з.ITEM_STACK.in(var1))));
   }
}
