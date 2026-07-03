package sg;

import com.google.gson.JsonObject;

public class Х3 extends г implements Щм {
   static до ID;

   public void test(ГЕ var1, мЕ var2, ЪЮ var3) {
      9O var4 = иЩ.getLootContext(var1, var3);
      this.triggerListeners(var1, var2x -> var2x.test(var2, var4));
   }

   protected 9н deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("item"));
      дН var5 = дН.deserializeJSONObject(var1, "entity", var3);
      return new 9н(var2, var4, var5);
   }

   public static void OЛ() {
      ID = new до("player_interacted_with_entity");
   }

   @Override
   public до getId() {
      return ID;
   }
}
