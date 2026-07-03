package sg;

import com.google.gson.JsonObject;

public class ЪГ extends эз implements lЫ {
   дН zombie;
   дН villager;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("zombie", this.zombie.serializeConditions(var1));
      var2.add("villager", this.villager.serializeConditions(var1));
      return var2;
   }

   public ЪГ(дН var1, дН var2, дН var3) {
      super(БЮ.ID, var1);
      this.zombie = var2;
      this.villager = var3;
   }

   public boolean test(9O var1, 9O var2) {
      return !this.zombie.testContext(var1) ? false : this.villager.testContext(var2);
   }

   public static ЪГ any() {
      return new ЪГ(дН.ANY_AND, дН.ANY_AND, дН.ANY_AND);
   }
}
