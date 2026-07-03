package sg;

import com.google.gson.JsonObject;

public class уэ extends эз implements lЫ {
   Ют item;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.item.serialize());
      return var2;
   }

   public static уэ forItem(Ют var0) {
      return new уэ(дН.ANY_AND, var0);
   }

   public уэ(дН var1, Ют var2) {
      super(1ч.ID, var1);
      this.item = var2;
   }

   public boolean test(мЕ var1) {
      return this.item.test(var1);
   }
}
