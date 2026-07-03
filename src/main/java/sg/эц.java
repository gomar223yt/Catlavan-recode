package sg;

import com.google.gson.JsonObject;

public class эц extends г implements Щм {
   static до ID;

   public static void Ш0() {
      ID = new до("target_hit");
   }

   @Override
   public до getId() {
      return ID;
   }

   public void test(ГЕ var1, ЪЮ var2, Ды var3, int var4) {
      9O var5 = иЩ.getLootContext(var1, var2);
      this.triggerListeners(var1, var3x -> var3x.test(var5, var3, var4));
   }

   public НЛ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      еу var4 = еу.fromJson(var1.get("signal_strength"));
      дН var5 = дН.deserializeJSONObject(var1, "projectile", var3);
      return new НЛ(var2, var4, var5);
   }
}
