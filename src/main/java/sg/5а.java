package sg;

import com.google.gson.JsonObject;

public class 5а extends эз implements lЫ {
   н弟 damage;
   дН entity;

   public static 5а forDamage(8л var0) {
      return new 5а(дН.ANY_AND, var0.build(), дН.ANY_AND);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("damage", this.damage.serialize());
      var2.add("entity", this.entity.serializeConditions(var1));
      return var2;
   }

   public boolean test(ГЕ var1, 9O var2, ЪЭ var3, float var4, float var5, boolean var6) {
      return !this.damage.test(var1, var3, var4, var5, var6) ? false : this.entity.testContext(var2);
   }

   public _а/* $VF was: 5а*/(дН var1, н弟 var2, дН var3) {
      super(弟х.ID, var1);
      this.damage = var2;
      this.entity = var3;
   }
}
