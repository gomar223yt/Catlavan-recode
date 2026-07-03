package sg;

import com.google.gson.JsonObject;

public class и8 extends эз implements lЫ {
   эя entered;
   эя exited;
   щ4 distance;

   public и8(дН var1, эя var2, эя var3, щ4 var4) {
      super(39.ID, var1);
      this.entered = var2;
      this.exited = var3;
      this.distance = var4;
   }

   public static и8 forDistance(щ4 var0) {
      return new и8(дН.ANY_AND, эя.ANY, эя.ANY, var0);
   }

   public boolean test(Oм var1, Ды var2, double var3, double var5, double var7) {
      if (!this.entered.test(var1, var2.x, var2.y, var2.z)) {
         return false;
      } else {
         return !this.exited.test(var1, var3, var5, var7) ? false : this.distance.test(var2.x, var2.y, var2.z, var3, var5, var7);
      }
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("entered", this.entered.serialize());
      var2.add("exited", this.exited.serialize());
      var2.add("distance", this.distance.serialize());
      return var2;
   }
}
