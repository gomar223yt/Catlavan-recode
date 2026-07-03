package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import java.util.Optional;
import java.util.UUID;

public class 9х extends DataFix {
   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "EntityStringUuidFix",
         this.getInputSchema().getType(7з.ENTITY),
         var0 -> var0.update(
               DSL.remainderFinder(),
               var0x -> {
                  Optional var1 = var0x.get("UUID").asString().result();
                  if (var1.isPresent()) {
                     UUID var2 = UUID.fromString((String)var1.get());
                     return var0x.remove("UUID")
                        .set("UUIDMost", var0x.createLong(var2.getMostSignificantBits()))
                        .set("UUIDLeast", var0x.createLong(var2.getLeastSignificantBits()));
                  } else {
                     return var0x;
                  }
               }
            )
      );
   }

   public _х/* $VF was: 9х*/(Schema var1, boolean var2) {
      super(var1, var2);
   }
}
