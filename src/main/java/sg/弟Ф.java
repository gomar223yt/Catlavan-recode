package sg;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

public class 弟Ф extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public static void Бю() {
      ID = new до("slide_down_block");
   }

   public void test(ГЕ var1, йщ var2) {
      this.triggerListeners(var1, var1x -> var1x.test(var2));
   }

   public 诶о deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Лм var4 = deserializeBlock(var1);
      衣л var5 = 衣л.deserializeProperties(var1.get("state"));
      if (var4 != null) {
         var5.forEachNotPresent(var4.getStateContainer(), var1x -> {
            throw new JsonSyntaxException("Block " + var4 + " has no property " + var1x);
         });
      }

      return new 诶о(var2, var4, var5);
   }

   private static Лм deserializeBlock(JsonObject var0) {
      if (var0.has("block")) {
         до var1 = new до(必Ь.getString(var0, "block"));
         return (Лм)2У.BLOCK.getOptional(var1).orElseThrow(() -> new JsonSyntaxException("Unknown block type '" + var1 + "'"));
      } else {
         return null;
      }
   }
}
