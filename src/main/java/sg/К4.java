package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class К4 implements 弟5 {
   public void serialize(JsonObject var1, КП var2, JsonSerializationContext var3) {
      var1.add("predicate", var2.predicate.serialize());
      var1.add("entity", var3.serialize(var2.target));
   }

   public КП deserialize(JsonObject var1, JsonDeserializationContext var2) {
      иЩ var3 = иЩ.deserialize(var1.get("predicate"));
      return new КП(var3, (9O$西)必Ь.deserializeClass(var1, "entity", var2, 9O$西.class));
   }
}
