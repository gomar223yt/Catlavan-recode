package sg;

import com.google.gson.JsonObject;

public class ИБ extends эз implements lЫ {
   Ют item;
   еу levels;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.item.serialize());
      var2.add("levels", this.levels.serialize());
      return var2;
   }

   public ИБ(дН var1, Ют var2, еу var3) {
      super(Сн.ID, var1);
      this.item = var2;
      this.levels = var3;
   }

   public static ИБ any() {
      return new ИБ(дН.ANY_AND, Ют.ANY, еу.UNBOUNDED);
   }

   public boolean test(мЕ var1, int var2) {
      return !this.item.test(var1) ? false : this.levels.test(var2);
   }
}
