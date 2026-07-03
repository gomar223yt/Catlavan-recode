package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Ээ extends СГ implements BiFunction {
   public Ээ(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      registerEntity(var1, var2, "minecraft:turtle");
      registerEntity(var1, var2, "minecraft:cod_mob");
      registerEntity(var1, var2, "minecraft:tropical_fish");
      registerEntity(var1, var2, "minecraft:salmon_mob");
      registerEntity(var1, var2, "minecraft:puffer_fish");
      registerEntity(var1, var2, "minecraft:phantom");
      registerEntity(var1, var2, "minecraft:dolphin");
      registerEntity(var1, var2, "minecraft:drowned");
      var1.register(var2, "minecraft:trident", var1x -> DSL.optionalFields("inBlockState", 7з.BLOCK_STATE.in(var1)));
      return var2;
   }

   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }
}
