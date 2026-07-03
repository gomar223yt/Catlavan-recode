package sg;

import com.google.gson.JsonObject;

public class бъ extends г implements Щм {
   static до ID;

   public 3 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН var4 = дН.deserializeJSONObject(var1, "parent", var3);
      дН var5 = дН.deserializeJSONObject(var1, "partner", var3);
      дН var6 = дН.deserializeJSONObject(var1, "child", var3);
      return new 3(var2, var4, var5, var6);
   }

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, Е_ var2, Е_ var3, вЮ var4) {
      9O var5 = иЩ.getLootContext(var1, var2);
      9O var6 = иЩ.getLootContext(var1, var3);
      9O var7 = var4 != null ? иЩ.getLootContext(var1, var4) : null;
      this.triggerListeners(var1, var3x -> var3x.test(var5, var6, var7));
   }

   public static void l55() {
      ID = new до("bred_animals");
   }
}
