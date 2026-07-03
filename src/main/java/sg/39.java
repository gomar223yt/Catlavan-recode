package sg;

import com.google.gson.JsonObject;

public class 39 extends г implements Щм {
   static до ID;

   public static void Зй() {
      ID = new до("nether_travel");
   }

   public void trigger(ГЕ var1, Ды var2) {
      this.triggerListeners(var1, var2x -> var2x.test(var1.getServerWorld(), var2, var1.getPosX(), var1.getPosY(), var1.getPosZ()));
   }

   public и8 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      эя var4 = эя.deserialize(var1.get("entered"));
      эя var5 = эя.deserialize(var1.get("exited"));
      щ4 var6 = щ4.deserialize(var1.get("distance"));
      return new и8(var2, var4, var5, var6);
   }

   @Override
   public до getId() {
      return ID;
   }
}
