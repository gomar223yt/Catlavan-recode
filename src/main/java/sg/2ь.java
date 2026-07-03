package sg;

import com.google.gson.JsonObject;

public class 2ь extends г implements Щм {
   до id;

   public _ь/* $VF was: 2ь*/(до var1) {
      this.id = var1;
   }

   @Override
   public до getId() {
      return this.id;
   }

   public Щю deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "location", var1);
      эя var5 = эя.deserialize(var4);
      return new Щю(this.id, var2, var5);
   }

   public void trigger(ГЕ var1) {
      this.triggerListeners(var1, var1x -> var1x.test(var1.getServerWorld(), var1.getPosX(), var1.getPosY(), var1.getPosZ()));
   }
}
