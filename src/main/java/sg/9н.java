package sg;

import com.google.gson.JsonObject;

public class 9н extends эз implements lЫ {
   Ют stack;
   дН entity;

   public boolean test(мЕ var1, 9O var2) {
      return !this.stack.test(var1) ? false : this.entity.testContext(var2);
   }

   public static 9н create(дН var0, чН var1, дН var2) {
      return new 9н(var0, var1.build(), var2);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.stack.serialize());
      var2.add("entity", this.entity.serializeConditions(var1));
      return var2;
   }

   public _н/* $VF was: 9н*/(дН var1, Ют var2, дН var3) {
      super(Х3.ID, var1);
      this.stack = var2;
      this.entity = var3;
   }
}
