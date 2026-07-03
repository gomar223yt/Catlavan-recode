package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ъч extends Аэ implements 弟5 {
   protected нд deserialize(JsonObject var1, JsonDeserializationContext var2, int var3, int var4, _Ъ[] var5, Р西[] var6) {
      ф9 var7 = 必Ь.getItem(var1, "name");
      return new нд(var7, var3, var4, var5, var6);
   }

   public void doSerialize(JsonObject var1, нд var2, JsonSerializationContext var3) {
      super.doSerialize(var1, (l4)var2, var3);
      до var4 = 2У.ITEM.getKey(var2.item);
      if (var4 == null) {
         throw new IllegalArgumentException("Can't serialize unknown item " + var2.item);
      } else {
         var1.addProperty("name", var4.toString());
      }
   }
}
