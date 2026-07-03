package sg;

import com.google.gson.JsonObject;

public class г5 extends эз implements lЫ {
   еу level;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("level", this.level.serialize());
      return var2;
   }

   public г5(дН var1, еу var2) {
      super(ЕI.ID, var1);
      this.level = var2;
   }

   public static г5 forLevel(еу var0) {
      return new г5(дН.ANY_AND, var0);
   }

   public boolean test(Цз var1) {
      return this.level.test(var1.getLevels());
   }
}
