package sg;

import com.google.gson.JsonObject;

public class БЮ extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public static void ЫС() {
      ID = new до("cured_zombie_villager");
   }

   public void trigger(ГЕ var1, ЭД var2, йИ var3) {
      9O var4 = иЩ.getLootContext(var1, var2);
      9O var5 = иЩ.getLootContext(var1, var3);
      this.triggerListeners(var1, var2x -> var2x.test(var4, var5));
   }

   public ЪГ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН var4 = дН.deserializeJSONObject(var1, "zombie", var3);
      дН var5 = дН.deserializeJSONObject(var1, "villager", var3);
      return new ЪГ(var2, var4, var5);
   }
}
