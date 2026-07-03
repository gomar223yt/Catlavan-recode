package sg;

import com.google.gson.JsonObject;

public class Ък extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public static void ЙЬ() {
      ID = new до("consume_item");
   }

   public void trigger(ГЕ var1, мЕ var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   public дф deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      return new дф(var2, Ют.deserialize(var1.get("item")));
   }
}
