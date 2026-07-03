package sg;

import com.google.gson.JsonObject;

public class Го extends эз implements lЫ {
   дН entity;

   public boolean test(9O var1) {
      return this.entity.testContext(var1);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("entity", this.entity.serializeConditions(var1));
      return var2;
   }

   public static Го any() {
      return new Го(дН.ANY_AND, дН.ANY_AND);
   }

   public static Го create(иЩ var0) {
      return new Го(дН.ANY_AND, дН.createAndFromEntityCondition(var0));
   }

   public Го(дН var1, дН var2) {
      super(0ь.ID, var1);
      this.entity = var2;
   }
}
