package sg;

import com.google.gson.JsonObject;

public class OЮ extends эз implements lЫ {
   дН entity;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("entity", this.entity.serializeConditions(var1));
      return var2;
   }

   public static OЮ summonedEntity(ОЩ var0) {
      return new OЮ(дН.ANY_AND, дН.createAndFromEntityCondition(var0.build()));
   }

   public OЮ(дН var1, дН var2) {
      super(мь.ID, var1);
      this.entity = var2;
   }

   public boolean test(9O var1) {
      return this.entity.testContext(var1);
   }
}
