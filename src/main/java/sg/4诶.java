package sg;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

public class 4诶 extends г implements Щм {
   static до ID;

   public void trigger(ГЕ var1, цМ var2, мЕ var3) {
      йщ var4 = var1.getServerWorld().getBlockState(var2);
      this.triggerListeners(var1, var4x -> var4x.test(var4, var2, var1.getServerWorld(), var3));
   }

   public static void ен() {
      ID = new до("placed_block");
   }

   public 99 deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Лм var4 = deserializeBlock(var1);
      衣л var5 = 衣л.deserializeProperties(var1.get("state"));
      if (var4 != null) {
         var5.forEachNotPresent(var4.getStateContainer(), var1x -> {
            throw new JsonSyntaxException("Block " + var4 + " has no property " + var1x + ":");
         });
      }

      эя var6 = эя.deserialize(var1.get("location"));
      Ют var7 = Ют.deserialize(var1.get("item"));
      return new 99(var2, var4, var5, var6, var7);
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
