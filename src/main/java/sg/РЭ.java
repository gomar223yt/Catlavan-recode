package sg;

import com.google.gson.JsonObject;

public class РЭ extends эз implements lЫ {
   до generatedLoot;

   public РЭ(дН var1, до var2) {
      super(lЛ.ID, var1);
      this.generatedLoot = var2;
   }

   public boolean test(до var1) {
      return this.generatedLoot.equals(var1);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.addProperty("loot_table", this.generatedLoot.toString());
      return var2;
   }

   public static РЭ create(до var0) {
      return new РЭ(дН.ANY_AND, var0);
   }
}
