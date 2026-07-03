package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class ВИ extends СГ implements BiFunction {
   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      func_233461_a_(var1, var2, "minecraft:furnace");
      func_233461_a_(var1, var2, "minecraft:smoker");
      func_233461_a_(var1, var2, "minecraft:blast_furnace");
      return var2;
   }

   public ВИ(int var1, Schema var2) {
      super(var1, var2);
   }

   private static void func_233461_a_(Schema var0, Map var1, String var2) {
      var0.register(
         var1,
         var2,
         () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0)), "RecipesUsed", DSL.compoundList(7з.RECIPE.in(var0), DSL.constType(DSL.intType())))
      );
   }
}
