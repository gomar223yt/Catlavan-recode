package sg;

import com.google.gson.JsonObject;

public class мь extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, ЪЮ var2) {
      9O var3 = иЩ.getLootContext(var1, var2);
      this.triggerListeners(var1, var1x -> var1x.test(var3));
   }

   public static void кб() {
      ID = new до("summoned_entity");
   }

   public OЮ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН var4 = дН.deserializeJSONObject(var1, "entity", var3);
      return new OЮ(var2, var4);
   }
}
