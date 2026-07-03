package sg;

import com.google.gson.JsonObject;

public class 诶о extends эз implements lЫ {
   Лм block;
   衣л stateCondition;

   public static 诶о create(Лм var0) {
      return new 诶о(дН.ANY_AND, var0, 衣л.EMPTY);
   }

   public boolean test(йщ var1) {
      return this.block != null && !var1.isIn(this.block) ? false : this.stateCondition.matches(var1);
   }

   public 诶о(дН var1, Лм var2, 衣л var3) {
      super(弟Ф.ID, var1);
      this.block = var2;
      this.stateCondition = var3;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (this.block != null) {
         var2.addProperty("block", 2У.BLOCK.getKey(this.block).toString());
      }

      var2.add("state", this.stateCondition.toJsonElement());
      return var2;
   }
}
