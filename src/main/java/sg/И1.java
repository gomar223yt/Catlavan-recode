package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;

public class И1 extends Аэ implements 弟5 {
   protected тБ deserialize(JsonObject var1, JsonDeserializationContext var2, int var3, int var4, _Ъ[] var5, Р西[] var6) {
      до var7 = new до(必Ь.getString(var1, "name"));
      еъ var8 = зж.getManager().getItemTags().get(var7);
      if (var8 == null) {
         throw new JsonParseException("Can't find tag: " + var7);
      } else {
         boolean var9 = 必Ь.getBoolean(var1, "expand");
         return new тБ(var8, var9, var3, var4, var5, var6);
      }
   }

   public void doSerialize(JsonObject var1, тБ var2, JsonSerializationContext var3) {
      super.doSerialize(var1, (l4)var2, var3);
      var1.addProperty("name", зж.getManager().getItemTags().getValidatedIdFromTag(var2.tag).toString());
      var1.addProperty("expand", var2.expand);
   }
}
