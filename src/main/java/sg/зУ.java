package sg;

import com.google.gson.JsonObject;

public class зУ extends эз implements lЫ {
   до recipe;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.addProperty("recipe", this.recipe.toString());
      return var2;
   }

   public зУ(дН var1, до var2) {
      super(юС.ID, var1);
      this.recipe = var2;
   }

   public boolean test(иЙ var1) {
      return this.recipe.equals(var1.getId());
   }
}
