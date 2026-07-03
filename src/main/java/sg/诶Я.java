package sg;

import com.google.gson.JsonObject;

public class 诶Я extends г implements Щм {
   static до ID;

   public Ш西 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      щ4 var4 = щ4.deserialize(var1.get("distance"));
      еу var5 = еу.fromJson(var1.get("duration"));
      return new Ш西(var2, var4, var5);
   }

   public static void 弟1() {
      ID = new до("levitation");
   }

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, Ды var2, int var3) {
      this.triggerListeners(var1, var3x -> var3x.test(var1, var2, var3));
   }
}
