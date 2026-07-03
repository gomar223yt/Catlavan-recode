package sg;

import com.google.gson.JsonObject;

public class 3 extends эз implements lЫ {
   дН parent;
   дН partner;
   дН child;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("parent", this.parent.serializeConditions(var1));
      var2.add("partner", this.partner.serializeConditions(var1));
      var2.add("child", this.child.serializeConditions(var1));
      return var2;
   }

   public static 3 forParent(ОЩ var0) {
      return new 3(дН.ANY_AND, дН.ANY_AND, дН.ANY_AND, дН.createAndFromEntityCondition(var0.build()));
   }

   public static 3 forAll(иЩ var0, иЩ var1, иЩ var2) {
      return new 3(дН.ANY_AND, дН.createAndFromEntityCondition(var0), дН.createAndFromEntityCondition(var1), дН.createAndFromEntityCondition(var2));
   }

   public boolean test(9O var1, 9O var2, 9O var3) {
      return this.child == дН.ANY_AND || var3 != null && this.child.testContext(var3)
         ? this.parent.testContext(var1) && this.partner.testContext(var2) || this.parent.testContext(var2) && this.partner.testContext(var1)
         : false;
   }

   public _/* $VF was: 3*/(дН var1, дН var2, дН var3, дН var4) {
      super(бъ.ID, var1);
      this.parent = var2;
      this.partner = var3;
      this.child = var4;
   }

   public static 3 any() {
      return new 3(дН.ANY_AND, дН.ANY_AND, дН.ANY_AND, дН.ANY_AND);
   }
}
