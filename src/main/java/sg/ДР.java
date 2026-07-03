package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import com.mojang.datafixers.util.Pair;
import java.lang.reflect.Type;
import java.util.function.Function;

class ДР implements JsonDeserializer, JsonSerializer {
   String id;
   String name;
   2У registry;
   Pair typeSerializer;
   Function typeFunction;

   public Object deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (var1.isJsonObject()) {
         JsonObject var4 = 必Ь.getJsonObject(var1, this.id);
         до var5 = new до(必Ь.getString(var4, this.name));
         ЯК var6 = (ЯК)this.registry.getOrDefault(var5);
         if (var6 == null) {
            throw new JsonSyntaxException("Unknown type '" + var5 + "'");
         } else {
            return var6.getSerializer().deserialize(var4, var3);
         }
      } else if (this.typeSerializer == null) {
         throw new UnsupportedOperationException("Object " + var1 + " can't be deserialized");
      } else {
         return ((РХ)this.typeSerializer.getSecond()).deserialize(var1, var3);
      }
   }

   private ДР(2У var1, String var2, String var3, Function var4, Pair var5) {
      this.registry = var1;
      this.id = var2;
      this.name = var3;
      this.typeFunction = var4;
      this.typeSerializer = var5;
   }

   public JsonElement serialize(Object var1, Type var2, JsonSerializationContext var3) {
      ЯК var4 = (ЯК)this.typeFunction.apply(var1);
      if (this.typeSerializer != null && this.typeSerializer.getFirst() == var4) {
         return ((РХ)this.typeSerializer.getSecond()).serializer(var1, var3);
      } else if (var4 == null) {
         throw new JsonSyntaxException("Unknown type: " + var1);
      } else {
         JsonObject var5 = new JsonObject();
         var5.addProperty(this.name, this.registry.getKey(var4).toString());
         var4.getSerializer().serialize(var5, var1, var3);
         return var5;
      }
   }
}
