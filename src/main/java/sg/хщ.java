package sg;

import com.google.gson.JsonObject;

public class хщ extends г implements Щм {
   static до ID;

   public static void _Е/* $VF was: 4Е*/() {
      ID = new до("shot_crossbow");
   }

   public void test(ГЕ var1, мЕ var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   @Override
   public до getId() {
      return ID;
   }

   public Р必 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("item"));
      return new Р必(var2, var4);
   }
}
