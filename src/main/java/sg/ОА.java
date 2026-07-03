package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;

public class ОА implements 弟5 {
   public зу deserialize(JsonObject var1, JsonDeserializationContext var2) {
      до var3 = new до(必Ь.getString(var1, "enchantment"));
      жЭ var4 = (жЭ)2У.ENCHANTMENT.getOptional(var3).orElseThrow(() -> new JsonParseException("Invalid enchantment id: " + var3));
      float[] var5 = (float[])必Ь.deserializeClass(var1, "chances", var2, float[].class);
      return new зу(var4, var5);
   }

   public void serialize(JsonObject var1, зу var2, JsonSerializationContext var3) {
      var1.addProperty("enchantment", 2У.ENCHANTMENT.getKey(var2.enchantment).toString());
      var1.add("chances", var3.serialize(var2.chances));
   }
}
