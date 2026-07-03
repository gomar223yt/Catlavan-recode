package sg;

import com.google.gson.JsonObject;

public class 弟х extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public 5а deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      н弟 var4 = н弟.deserialize(var1.get("damage"));
      дН var5 = дН.deserializeJSONObject(var1, "entity", var3);
      return new 5а(var2, var4, var5);
   }

   public void trigger(ГЕ var1, ЪЮ var2, ЪЭ var3, float var4, float var5, boolean var6) {
      9O var7 = иЩ.getLootContext(var1, var2);
      this.triggerListeners(var1, var6x -> var6x.test(var1, var7, var3, var4, var5, var6));
   }

   public static void цЩ() {
      ID = new до("player_hurt_entity");
   }
}
