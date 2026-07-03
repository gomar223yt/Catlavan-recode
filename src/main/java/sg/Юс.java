package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import org.apache.logging.log4j.Logger;

public class Юс extends ДД {
   TypeReference reference;
   Logger LOGGER;

   public Юс(Schema var1) {
      super(var1, 7з.LEVEL);
   }

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "LevelUUIDFix",
         this.getInputSchema().getType(this.reference),
         var1 -> var1.updateTyped(DSL.remainderFinder(), var1x -> var1x.update(DSL.remainderFinder(), var1xx -> {
                  var1xx = this.func_233315_d_(var1xx);
                  var1xx = this.func_233314_c_(var1xx);
                  return this.func_233313_b_(var1xx);
               }))
      );
   }

   private Dynamic func_233313_b_(Dynamic var1) {
      return func_233058_a_(var1, "WanderingTraderId", "WanderingTraderId").orElse(var1);
   }

   private Dynamic func_233314_c_(Dynamic var1) {
      return var1.update(
         "DimensionData",
         var0 -> var0.updateMapValues(
               var0x -> var0x.mapSecond(var0xx -> var0xx.update("DragonFight", var0xxx -> func_233064_c_(var0xxx, "DragonUUID", "Dragon").orElse(var0xxx)))
            )
      );
   }

   private Dynamic func_233315_d_(Dynamic var1) {
      return var1.update(
         "CustomBossEvents",
         var0 -> var0.updateMapValues(
               var0x -> var0x.mapSecond(
                     var0xx -> var0xx.update("Players", var1x -> var0xx.createList(var1x.asStream().map(var0xxxx -> func_233054_a_(var0xxxx).orElseGet(() -> {
                                 LOGGER.warn("CustomBossEvents contains invalid UUIDs.");
                                 return (Dynamic)var0xxxx;
                              }))))
                  )
            )
      );
   }
}
