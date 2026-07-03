package sg;

import com.google.gson.JsonObject;

public class 0ь extends г implements Щм {
   static до ID;

   public Го deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН var4 = дН.deserializeJSONObject(var1, "entity", var3);
      return new Го(var2, var4);
   }

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, Е_ var2) {
      9O var3 = иЩ.getLootContext(var1, var2);
      this.triggerListeners(var1, var1x -> var1x.test(var3));
   }

   public static void чи() {
      ID = new до("tame_animal");
   }
}
