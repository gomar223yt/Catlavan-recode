package sg;

import com.google.gson.JsonObject;

public class У衣 extends эз implements lЫ {
   Лм block;
   Ют itemPredicate;
   еу beesContained;

   public static У衣 createNewInstance(Лм var0, чН var1, еу var2) {
      return new У衣(дН.ANY_AND, var0, var1.build(), var2);
   }

   public boolean test(Лм var1, мЕ var2, int var3) {
      if (this.block != null && var1 != this.block) {
         return false;
      } else {
         return !this.itemPredicate.test(var2) ? false : this.beesContained.test(var3);
      }
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (this.block != null) {
         var2.addProperty("block", 2У.BLOCK.getKey(this.block).toString());
      }

      var2.add("item", this.itemPredicate.serialize());
      var2.add("num_bees_inside", this.beesContained.serialize());
      return var2;
   }

   public У衣(дН var1, Лм var2, Ют var3, еу var4) {
      super(РД.ID, var1);
      this.block = var2;
      this.itemPredicate = var3;
      this.beesContained = var4;
   }
}
