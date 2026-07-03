package sg;

import com.google.gson.JsonObject;

public class 西Р extends эз implements lЫ {
   эя location;
   Ют stack;

   public 西Р(дН var1, эя var2, Ют var3) {
      super(й3.ID, var1);
      this.location = var2;
      this.stack = var3;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("location", this.location.serialize());
      var2.add("item", this.stack.serialize());
      return var2;
   }

   public static 西Р create(ЦН var0, чН var1) {
      return new 西Р(дН.ANY_AND, var0.build(), var1.build());
   }

   public boolean test(йщ var1, Oм var2, цМ var3, мЕ var4) {
      return !this.location.test(var2, (double)var3.getX() + 0.5, (double)var3.getY() + 0.5, (double)var3.getZ() + 0.5) ? false : this.stack.test(var4);
   }
}
