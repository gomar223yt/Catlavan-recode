package sg;

import com.google.gson.JsonObject;

public class ея extends г implements Щм {
   static до ID;

   public void testForAll(ГЕ var1, мд var2, мд var3) {
      this.triggerListeners(var1, var2x -> var2x.test(var2, var3));
   }

   public static void б4() {
      ID = new до("changed_dimension");
   }

   public 衣В deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      мд var4 = var1.has("from") ? мд.getOrCreateKey(2У.WORLD_KEY, new до(必Ь.getString(var1, "from"))) : null;
      мд var5 = var1.has("to") ? мд.getOrCreateKey(2У.WORLD_KEY, new до(必Ь.getString(var1, "to"))) : null;
      return new 衣В(var2, var4, var5);
   }

   @Override
   public до getId() {
      return ID;
   }
}
