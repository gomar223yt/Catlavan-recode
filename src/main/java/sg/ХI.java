package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class ХI extends И implements BiFunction {
   public ХI(Schema var1, boolean var2) {
      super(var1, var2, "EntityArmorStandSilentFix", 7з.ENTITY, "ArmorStand");
   }

   public Dynamic fixTag(Dynamic var1) {
      return var1.get("Silent").asBoolean(false) && !var1.get("Marker").asBoolean(false) ? var1.remove("Silent") : var1;
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), this::fixTag);
   }
}
