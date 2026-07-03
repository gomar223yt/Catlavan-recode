package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class С0 extends И implements BiFunction {
   private Dynamic func_233329_d_(Dynamic var1) {
      return var1.createMap(ImmutableMap.of(var1.createString("value"), var1));
   }

   private Dynamic func_233327_b_(Dynamic var1) {
      return var1.update("memories", this::func_233328_c_);
   }

   private Dynamic func_233328_c_(Dynamic var1) {
      return var1.updateMapValues(this::func_233325_a_);
   }

   private Pair func_233325_a_(Pair var1) {
      return var1.mapSecond(this::func_233329_d_);
   }

   public Dynamic func_233326_a_(Dynamic var1) {
      return var1.update("Brain", this::func_233327_b_);
   }

   public С0(Schema var1, String var2) {
      super(var1, false, "Memory expiry data fix (" + var2 + ")", 7з.ENTITY, var2);
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), this::func_233326_a_);
   }
}
