package sg;

import com.google.gson.JsonObject;

public class см extends эз implements lЫ {
   Ют stack;
   дН entity;

   public см(дН var1, Ют var2, дН var3) {
      super(уТ.ID, var1);
      this.stack = var2;
      this.entity = var3;
   }

   public static см create(дН var0, чН var1, дН var2) {
      return new см(var0, var1.build(), var2);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.stack.serialize());
      var2.add("entity", this.entity.serializeConditions(var1));
      return var2;
   }

   public boolean test(ГЕ var1, мЕ var2, 9O var3) {
      return !this.stack.test(var2) ? false : this.entity.testContext(var3);
   }
}
