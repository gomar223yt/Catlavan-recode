package sg;

import com.google.gson.JsonObject;

public class тч extends эз implements lЫ {
   дН villager;
   Ют item;

   public тч(дН var1, дН var2, Ют var3) {
      super(8Ъ.ID, var1);
      this.villager = var2;
      this.item = var3;
   }

   public boolean test(9O var1, мЕ var2) {
      return !this.villager.testContext(var1) ? false : this.item.test(var2);
   }

   public static тч any() {
      return new тч(дН.ANY_AND, дН.ANY_AND, Ют.ANY);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.item.serialize());
      var2.add("villager", this.villager.serializeConditions(var1));
      return var2;
   }
}
