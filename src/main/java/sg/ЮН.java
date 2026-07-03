package sg;

import com.google.gson.JsonObject;

public class ЮН extends г implements Щм {
   static до ID;

   public void trigger(ГЕ var1, цМ var2) {
      double var3 = var1.getPosX() - (double)var2.getX();
      double var5 = var1.getPosZ() - (double)var2.getZ();
      double var7 = var3 * var3 + var5 * var5;
      this.triggerListeners(var1, var2x -> var2x.test(var7));
   }

   public static void а9() {
      ID = new до("used_ender_eye");
   }

   @Override
   public до getId() {
      return ID;
   }

   public Иш deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      ЯЫ var4 = ЯЫ.fromJson(var1.get("distance"));
      return new Иш(var2, var4);
   }
}
