package sg;

import com.google.gson.JsonObject;

public class 8Ъ extends г implements Щм {
   static до ID;

   public тч deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН var4 = дН.deserializeJSONObject(var1, "villager", var3);
      Ют var5 = Ют.deserialize(var1.get("item"));
      return new тч(var2, var4, var5);
   }

   @Override
   public до getId() {
      return ID;
   }

   public static void хш() {
      ID = new до("villager_trade");
   }

   public void test(ГЕ var1, ЭЧ var2, мЕ var3) {
      9O var4 = иЩ.getLootContext(var1, var2);
      this.triggerListeners(var1, var2x -> var2x.test(var4, var3));
   }
}
