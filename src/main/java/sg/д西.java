package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;

public class д西 extends И {
   public Dynamic func_233403_a_(Dynamic var1) {
      return var1.get("NoGravity").asBoolean(false) ? var1.set("NoGravity", var1.createBoolean(false)) : var1;
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), this::func_233403_a_);
   }

   public д西(Schema var1, boolean var2) {
      super(var1, var2, "StriderGravityFix", 7з.ENTITY, "minecraft:strider");
   }
}
