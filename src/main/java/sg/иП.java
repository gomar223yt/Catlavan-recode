package sg;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

public class иП extends г implements Щм {
   static до ID;

   public void trigger(ГЕ var1, хи var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   public иШ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      хи var4 = null;
      if (var1.has("potion")) {
         до var5 = new до(必Ь.getString(var1, "potion"));
         var4 = (хи)2У.POTION.getOptional(var5).orElseThrow(() -> new JsonSyntaxException("Unknown potion '" + var5 + "'"));
      }

      return new иШ(var2, var4);
   }

   public static void _Д/* $VF was: 8Д*/() {
      ID = new до("brewed_potion");
   }

   @Override
   public до getId() {
      return ID;
   }
}
