package sg;

import com.google.gson.JsonObject;

public class lЛ extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   protected РЭ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      до var4 = new до(必Ь.getString(var1, "loot_table"));
      return new РЭ(var2, var4);
   }

   public void test(ГЕ var1, до var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   public static void яМ() {
      ID = new до("player_generates_container_loot");
   }
}
