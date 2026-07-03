package sg;

import com.google.gson.JsonObject;

public class 2у extends эз implements lЫ {
   н弟 damage;

   public static 2у forDamage(8л var0) {
      return new 2у(дН.ANY_AND, var0.build());
   }

   public _у/* $VF was: 2у*/(дН var1, н弟 var2) {
      super(Эу.ID, var1);
      this.damage = var2;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("damage", this.damage.serialize());
      return var2;
   }

   public boolean test(ГЕ var1, ЪЭ var2, float var3, float var4, boolean var5) {
      return this.damage.test(var1, var2, var3, var4, var5);
   }
}
