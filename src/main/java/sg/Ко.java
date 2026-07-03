package sg;

import com.google.gson.JsonObject;

public class Ко extends эз implements lЫ {
   Лм block;
   衣л properties;

   public Ко(дН var1, Лм var2, 衣л var3) {
      super(ЗЮ.ID, var1);
      this.block = var2;
      this.properties = var3;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (this.block != null) {
         var2.addProperty("block", 2У.BLOCK.getKey(this.block).toString());
      }

      var2.add("state", this.properties.toJsonElement());
      return var2;
   }

   public boolean test(йщ var1) {
      return this.block != null && !var1.isIn(this.block) ? false : this.properties.matches(var1);
   }

   public static Ко forBlock(Лм var0) {
      return new Ко(дН.ANY_AND, var0, 衣л.EMPTY);
   }
}
