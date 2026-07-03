package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Ъш extends СГ implements BiFunction {
   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         false,
         7з.ADVANCEMENTS,
         () -> DSL.optionalFields(
               "minecraft:adventure/adventuring_time",
               DSL.optionalFields("criteria", DSL.compoundList(7з.BIOME.in(var1), DSL.constType(DSL.string()))),
               "minecraft:adventure/kill_a_mob",
               DSL.optionalFields("criteria", DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.string()))),
               "minecraft:adventure/kill_all_mobs",
               DSL.optionalFields("criteria", DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.string()))),
               "minecraft:husbandry/bred_all_animals",
               DSL.optionalFields("criteria", DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.string())))
            )
      );
      var1.registerType(false, 7з.BIOME, () -> DSL.constType(func_233457_a_()));
      var1.registerType(false, 7з.ENTITY_NAME, () -> DSL.constType(func_233457_a_()));
   }

   public Ъш(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      var1.registerSimple(var2, "minecraft:bed");
      return var2;
   }
}
