package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;

public class И_ extends ДД {
   TypeReference reference;

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "PlayerUUIDFix",
         this.getInputSchema().getType(this.reference),
         var0 -> {
            OpticFinder var1 = var0.getType().findField("RootVehicle");
            return var0.updateTyped(
                  var1, var1.type(), var0x -> var0x.update(DSL.remainderFinder(), var0xx -> func_233064_c_(var0xx, "Attach", "Attach").orElse(var0xx))
               )
               .update(DSL.remainderFinder(), var0x -> яЬ.func_233214_c_(яЬ.func_233212_b_(var0x)));
         }
      );
   }

   public И_(Schema var1) {
      super(var1, 7з.PLAYER);
   }
}
