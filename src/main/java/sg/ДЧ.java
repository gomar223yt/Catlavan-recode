package sg;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.stream.Stream;

public class ДЧ extends DataFix {
   private static Dynamic updateChildren(Dynamic var0) {
      return var0.asStreamOpt().map(ДЧ::updateChildren).map(var0::createList).result().orElse(var0);
   }

   private static Stream updateChildren(Stream var0) {
      return var0.map(var0x -> {
         String var1 = var0x.get("id").asString("");
         if ("ViF".equals(var1)) {
            return updateSingleField(var0x);
         } else {
            return "ViDF".equals(var1) ? updateDoubleField(var0x) : var0x;
         }
      });
   }

   private Dynamic fixTag(Dynamic var1) {
      return var1.update("Children", ДЧ::updateChildren);
   }

   private static Dynamic updateSingleField(Dynamic var0) {
      var0 = updateCrop(var0, "CA");
      return updateCrop(var0, "CB");
   }

   public ДЧ(Schema var1, boolean var2) {
      super(var1, var2);
   }

   private static Dynamic updateCrop(Dynamic var0, String var1) {
      return var0.get(var1).asNumber().result().isPresent() ? var0.set(var1, бO.getFixedNBTForID(var0.get(var1).asInt(0) << 4)) : var0;
   }

   private static Dynamic updateDoubleField(Dynamic var0) {
      var0 = updateCrop(var0, "CA");
      var0 = updateCrop(var0, "CB");
      var0 = updateCrop(var0, "CC");
      return updateCrop(var0, "CD");
   }

   public TypeRewriteRule makeRule() {
      return this.writeFixAndRead(
         "SavedDataVillageCropFix", this.getInputSchema().getType(7з.STRUCTURE_FEATURE), this.getOutputSchema().getType(7з.STRUCTURE_FEATURE), this::fixTag
      );
   }
}
