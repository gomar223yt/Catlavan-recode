package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Arrays;

public class 必ц extends ЬЛ implements 弟5 {
   public зц deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      пЯ[] var4 = (пЯ[])必Ь.deserializeClass(var1, "entries", var2, пЯ[].class);
      return new зц(var3, Arrays.asList(var4));
   }

   public void serialize(JsonObject var1, зц var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("entries", var3.serialize(var2.field_215924_a));
   }
}
