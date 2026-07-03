package sg;

import com.google.gson.JsonObject;

public class Л5 extends г implements Щм {
   до id;

   public void trigger(ГЕ var1, ЪЮ var2, ЪЭ var3) {
      9O var4 = иЩ.getLootContext(var1, var2);
      this.triggerListeners(var1, var3x -> var3x.test(var1, var4, var3));
   }

   public Лщ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      return new Лщ(this.id, var2, дН.deserializeJSONObject(var1, "entity", var3), СЕ.deserialize(var1.get("killing_blow")));
   }

   public Л5(до var1) {
      this.id = var1;
   }

   @Override
   public до getId() {
      return this.id;
   }
}
