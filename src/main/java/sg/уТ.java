package sg;

import com.google.gson.JsonObject;

public class уТ extends г implements Щм {
   static до ID;

   protected см deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("item"));
      дН var5 = дН.deserializeJSONObject(var1, "entity", var3);
      return new см(var2, var4, var5);
   }

   public static void _П() {
      ID = new до("thrown_item_picked_up_by_entity");
   }

   @Override
   public до getId() {
      return ID;
   }

   public void test(ГЕ var1, мЕ var2, ЪЮ var3) {
      9O var4 = иЩ.getLootContext(var1, var3);
      this.triggerListeners(var1, var3x -> var3x.test(var1, var2, var4));
   }
}
