package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Optional;
import java.util.function.BiFunction;

public class ог extends DataFix implements BiFunction {
   private Dynamic fixTag(Dynamic var1) {
      Optional var2 = var1.get("display").result();
      if (var2.isPresent()) {
         Dynamic var3 = (Dynamic)var2.get();
         Optional var4 = var3.get("Name").asString().result();
         if (var4.isPresent()) {
            var3 = var3.set("Name", var3.createString(щЖ$西.toJson(new аЖ((String)var4.get()))));
         } else {
            Optional var5 = var3.get("LocName").asString().result();
            if (var5.isPresent()) {
               var3 = var3.set("Name", var3.createString(щЖ$西.toJson(new йа((String)var5.get()))));
               var3 = var3.remove("LocName");
            }
         }

         return var1.set("display", var3);
      } else {
         return var1;
      }
   }

   public ог(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.ITEM_STACK);
      OpticFinder var2 = var1.findField("tag");
      return this.fixTypeEverywhereTyped(
         "ItemCustomNameToComponentFix", var1, var2x -> var2x.updateTyped(var2, var1xx -> var1xx.update(DSL.remainderFinder(), this::fixTag))
      );
   }
}
