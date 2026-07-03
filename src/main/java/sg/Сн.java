package sg;

import com.google.gson.JsonObject;

public class Сн extends г implements Щм {
   static до ID;

   public ИБ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("item"));
      еу var5 = еу.fromJson(var1.get("levels"));
      return new ИБ(var2, var4, var5);
   }

   public static void _зЙ() {
      ID = new до("enchanted_item");
   }

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, мЕ var2, int var3) {
      this.triggerListeners(var1, var2x -> var2x.test(var2, var3));
   }
}
