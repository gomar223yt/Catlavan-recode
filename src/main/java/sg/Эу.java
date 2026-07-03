package sg;

import com.google.gson.JsonObject;

public class Эу extends г implements Щм {
   static до ID;

   public static void ЧЭ() {
      ID = new до("entity_hurt_player");
   }

   public void trigger(ГЕ var1, ЪЭ var2, float var3, float var4, boolean var5) {
      this.triggerListeners(var1, var5x -> var5x.test(var1, var2, var3, var4, var5));
   }

   public 2у deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      н弟 var4 = н弟.deserialize(var1.get("damage"));
      return new 2у(var2, var4);
   }

   @Override
   public до getId() {
      return ID;
   }
}
