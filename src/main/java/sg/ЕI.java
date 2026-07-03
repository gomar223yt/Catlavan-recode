package sg;

import com.google.gson.JsonObject;

public class ЕI extends г implements Щм {
   static до ID;

   public г5 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      еу var4 = еу.fromJson(var1.get("level"));
      return new г5(var2, var4);
   }

   @Override
   public до getId() {
      return ID;
   }

   public static void ИЪ() {
      ID = new до("construct_beacon");
   }

   public void trigger(ГЕ var1, Цз var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }
}
