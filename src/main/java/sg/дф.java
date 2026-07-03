package sg;

import com.google.gson.JsonObject;

public class дф extends эз implements lЫ {
   Ют item;

   public static дф any() {
      return new дф(дН.ANY_AND, Ют.ANY);
   }

   public boolean test(мЕ var1) {
      return this.item.test(var1);
   }

   public static дф forItem(Ж弟 var0) {
      return new дф(дН.ANY_AND, new Ют((еъ)null, var0.asItem(), еу.UNBOUNDED, еу.UNBOUNDED, ЪК.enchantments, ЪК.enchantments, (хи)null, дО.ANY));
   }

   public дф(дН var1, Ют var2) {
      super(Ък.ID, var1);
      this.item = var2;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.item.serialize());
      return var2;
   }
}
