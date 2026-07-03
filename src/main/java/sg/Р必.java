package sg;

import com.google.gson.JsonObject;

public class Р必 extends эз implements lЫ {
   Ют itemPredicate;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.itemPredicate.serialize());
      return var2;
   }

   public Р必(дН var1, Ют var2) {
      super(хщ.ID, var1);
      this.itemPredicate = var2;
   }

   public static Р必 create(Ж弟 var0) {
      return new Р必(дН.ANY_AND, чН.create().item(var0).build());
   }

   public boolean test(мЕ var1) {
      return this.itemPredicate.test(var1);
   }
}
