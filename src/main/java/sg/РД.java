package sg;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

public class РД extends г implements Щм {
   static до ID;

   public static void Бц() {
      ID = new до("bee_nest_destroyed");
   }

   public void test(ГЕ var1, Лм var2, мЕ var3, int var4) {
      this.triggerListeners(var1, var3x -> var3x.test(var2, var3, var4));
   }

   public У衣 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Лм var4 = deserializeBlock(var1);
      Ют var5 = Ют.deserialize(var1.get("item"));
      еу var6 = еу.fromJson(var1.get("num_bees_inside"));
      return new У衣(var2, var4, var5, var6);
   }

   @Override
   public до getId() {
      return ID;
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
