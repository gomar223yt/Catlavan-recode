package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;

public class Iм implements 弟5 {
   public void serialize(JsonObject var1, 1Г var2, JsonSerializationContext var3) {
      var1.addProperty("block", 2У.BLOCK.getKey(var2.block).toString());
      var1.add("properties", var2.properties.toJsonElement());
   }

   public 1Г deserialize(JsonObject var1, JsonDeserializationContext var2) {
      до var3 = new до(必Ь.getString(var1, "block"));
      Лм var4 = (Лм)2У.BLOCK.getOptional(var3).orElseThrow(() -> new IllegalArgumentException("Can't find block " + var3));
      衣л var5 = 衣л.deserializeProperties(var1.get("properties"));
      var5.forEachNotPresent(var4.getStateContainer(), var1x -> {
         throw new JsonSyntaxException("Block " + var4 + " has no property " + var1x);
      });
      return new 1Г(var4, var5);
   }
}
