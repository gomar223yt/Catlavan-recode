package sg;

import com.google.gson.JsonObject;

public class O4 extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, мЕ var2, int var3) {
      this.triggerListeners(var1, var2x -> var2x.test(var2, var3));
   }

   public 3Ш deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("item"));
      еу var5 = еу.fromJson(var1.get("durability"));
      еу var6 = еу.fromJson(var1.get("delta"));
      return new 3Ш(var2, var4, var5, var6);
   }

   public static void сю() {
      ID = new до("item_durability_changed");
   }
}
