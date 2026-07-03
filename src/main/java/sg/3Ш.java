package sg;

import com.google.gson.JsonObject;

public class 3Ш extends эз implements lЫ {
   Ют item;
   еу durability;
   еу delta;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("item", this.item.serialize());
      var2.add("durability", this.durability.serialize());
      var2.add("delta", this.delta.serialize());
      return var2;
   }

   public boolean test(мЕ var1, int var2) {
      if (!this.item.test(var1)) {
         return false;
      } else {
         return !this.durability.test(var1.getMaxDamage() - var2) ? false : this.delta.test(var1.getDamage() - var2);
      }
   }

   public _Ш/* $VF was: 3Ш*/(дН var1, Ют var2, еу var3, еу var4) {
      super(O4.ID, var1);
      this.item = var2;
      this.durability = var3;
      this.delta = var4;
   }

   public static 3Ш create(дН var0, Ют var1, еу var2) {
      return new 3Ш(var0, var1, var2, еу.UNBOUNDED);
   }
}
