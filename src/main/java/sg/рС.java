package sg;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.function.Consumer;

public class рС extends DataFix implements Consumer {
   public рС(Schema var1, boolean var2) {
      super(var1, var2);
   }

   private static Dynamic fixTag(Dynamic var0) {
      boolean var1 = var0.get("Children").asStreamOpt().map(var0x -> var0x.allMatch(рС::isIglooPiece)).result().orElse(false);
      return var1 ? var0.set("id", var0.createString("Igloo")).remove("Children") : var0.update("Children", рС::removeIglooPieces);
   }

   protected TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.STRUCTURE_FEATURE);
      Type var2 = this.getOutputSchema().getType(7з.STRUCTURE_FEATURE);
      return this.writeFixAndRead("IglooMetadataRemovalFix", var1, var2, рС::fixTag);
   }

   private static Dynamic removeIglooPieces(Dynamic var0) {
      return var0.asStreamOpt().map(var0x -> var0x.filter(var0xx -> !isIglooPiece(var0xx))).map(var0::createList).result().orElse(var0);
   }

   private static boolean isIglooPiece(Dynamic var0) {
      return var0.get("id").asString("").equals("Iglu");
   }
}
