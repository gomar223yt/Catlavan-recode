package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import java.util.Optional;
import java.util.function.BiFunction;

public class Пч extends И implements BiFunction {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), var0 -> {
         Optional var1x = var0.get("Xp").asNumber().result();
         if (!var1x.isPresent()) {
            int var2 = var0.get("VillagerData").get("level").asInt(1);
            return var0.set("Xp", var0.createInt(А西.func_223001_a(var2)));
         } else {
            return var0;
         }
      });
   }

   public Пч(Schema var1, boolean var2) {
      super(var1, var2, "Zombie Villager XP rebuild", 7з.ENTITY, "minecraft:zombie_villager");
   }
}
