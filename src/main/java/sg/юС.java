package sg;

import com.google.gson.JsonObject;

public class юС extends г implements Щм {
   static до ID;

   public зУ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      до var4 = new до(必Ь.getString(var1, "recipe"));
      return new зУ(var2, var4);
   }

   public static void Ис() {
      ID = new до("recipe_unlocked");
   }

   public void trigger(ГЕ var1, иЙ var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   @Override
   public до getId() {
      return ID;
   }

   public static зУ create(до var0) {
      return new зУ(дН.ANY_AND, var0);
   }
}
