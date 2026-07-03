package sg;

import com.google.gson.JsonObject;

public class р2 extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public ОЪ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      О西 var4 = О西.deserialize(var1.get("effects"));
      return new ОЪ(var2, var4);
   }

   public static void Вп() {
      ID = new до("effects_changed");
   }

   public void trigger(ГЕ var1) {
      this.triggerListeners(var1, var1x -> var1x.test(var1));
   }
}
