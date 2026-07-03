package sg;

import com.google.gson.JsonObject;

public class 1ч extends г implements Щм {
   static до ID;

   public static void тЪ() {
      ID = new до("filled_bucket");
   }

   public void trigger(ГЕ var1, мЕ var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   @Override
   public до getId() {
      return ID;
   }

   public уэ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("item"));
      return new уэ(var2, var4);
   }
}
