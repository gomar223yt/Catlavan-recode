package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class юХ extends СГ implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.put("minecraft:command_block_minecart", (Supplier)var2.remove("minecraft:commandblock_minecart"));
      var2.put("minecraft:end_crystal", (Supplier)var2.remove("minecraft:ender_crystal"));
      var2.put("minecraft:snow_golem", (Supplier)var2.remove("minecraft:snowman"));
      var2.put("minecraft:evoker", (Supplier)var2.remove("minecraft:evocation_illager"));
      var2.put("minecraft:evoker_fangs", (Supplier)var2.remove("minecraft:evocation_fangs"));
      var2.put("minecraft:illusioner", (Supplier)var2.remove("minecraft:illusion_illager"));
      var2.put("minecraft:vindicator", (Supplier)var2.remove("minecraft:vindication_illager"));
      var2.put("minecraft:iron_golem", (Supplier)var2.remove("minecraft:villager_golem"));
      var2.put("minecraft:experience_orb", (Supplier)var2.remove("minecraft:xp_orb"));
      var2.put("minecraft:experience_bottle", (Supplier)var2.remove("minecraft:xp_bottle"));
      var2.put("minecraft:eye_of_ender", (Supplier)var2.remove("minecraft:eye_of_ender_signal"));
      var2.put("minecraft:firework_rocket", (Supplier)var2.remove("minecraft:fireworks_rocket"));
      return var2;
   }

   public юХ(int var1, Schema var2) {
      super(var1, var2);
   }
}
