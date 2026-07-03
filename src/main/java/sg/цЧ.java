package sg;

import com.google.gson.JsonObject;

public class цЧ extends эз implements lЫ {
   Ют item;

   public цЧ(дН var1, Ют var2) {
      super(ЕO.ID, var1);
      this.item = var2;
   }

   public boolean test(мЕ var1) {
      return this.item.test(var1);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.item.serialize());
      return var2;
   }

   public static цЧ usedTotem(Ж弟 var0) {
      return new цЧ(дН.ANY_AND, чН.create().item(var0).build());
   }
}
