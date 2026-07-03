package sg;

import com.google.gson.JsonObject;

public class 99 extends эз implements lЫ {
   Лм block;
   衣л properties;
   эя location;
   Ют item;

   public _9/* $VF was: 99*/(дН var1, Лм var2, 衣л var3, эя var4, Ют var5) {
      super(4诶.ID, var1);
      this.block = var2;
      this.properties = var3;
      this.location = var4;
      this.item = var5;
   }

   public static 99 placedBlock(Лм var0) {
      return new 99(дН.ANY_AND, var0, 衣л.EMPTY, эя.ANY, Ют.ANY);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (this.block != null) {
         var2.addProperty("block", 2У.BLOCK.getKey(this.block).toString());
      }

      var2.add("state", this.properties.toJsonElement());
      var2.add("location", this.location.serialize());
      var2.add("item", this.item.serialize());
      return var2;
   }

   public boolean test(йщ var1, цМ var2, Oм var3, мЕ var4) {
      if (this.block != null && !var1.isIn(this.block)) {
         return false;
      } else if (!this.properties.matches(var1)) {
         return false;
      } else {
         return !this.location.test(var3, (float)var2.getX(), (float)var2.getY(), (float)var2.getZ()) ? false : this.item.test(var4);
      }
   }
}
