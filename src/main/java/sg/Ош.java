package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import org.apache.logging.log4j.Logger;

public class Ош extends ДД {
   Logger LOGGER;
   TypeReference reference;

   public Ош(Schema var1) {
      super(var1, 7з.SAVED_DATA);
   }

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "SavedDataUUIDFix",
         this.getInputSchema().getType(this.reference),
         var0 -> var0.updateTyped(
               var0.getType().findField("data"),
               var0x -> var0x.update(
                     DSL.remainderFinder(),
                     var0xx -> var0xx.update(
                           "Raids",
                           var0xxx -> var0xxx.createList(
                                 var0xxx.asStream()
                                    .map(
                                       var0xxxx -> var0xxxx.update(
                                             "HeroesOfTheVillage",
                                             var0xxxxx -> var0xxxxx.createList(
                                                   var0xxxxx.asStream().map(var0xxxxxx -> func_233065_d_(var0xxxxxx, "UUIDMost", "UUIDLeast").orElseGet(() -> {
                                                         LOGGER.warn("HeroesOfTheVillage contained invalid UUIDs.");
                                                         return (Dynamic)var0xxxxxx;
                                                      }))
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }
}
