package sg;

import com.google.gson.JsonObject;

public class иШ extends эз implements lЫ {
   хи potion;

   public иШ(дН var1, хи var2) {
      super(иП.ID, var1);
      this.potion = var2;
   }

   public boolean test(хи var1) {
      return this.potion == null || this.potion == var1;
   }

   public static иШ brewedPotion() {
      return new иШ(дН.ANY_AND, (хи)null);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (this.potion != null) {
         var2.addProperty("potion", 2У.POTION.getKey(this.potion).toString());
      }

      return var2;
   }
}
