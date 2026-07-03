package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

public class нн implements JsonDeserializer {
   private String parseTexture(JsonObject var1) {
      return 必Ь.getString(var1, "texture");
   }

   public сл deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      弟l var5 = this.parseCullFace(var4);
      int var6 = this.parseTintIndex(var4);
      String var7 = this.parseTexture(var4);
      еЫ var8 = (еЫ)var3.deserialize(var4, еЫ.class);
      return new сл(var5, var6, var7, var8);
   }

   private 弟l parseCullFace(JsonObject var1) {
      String var2 = 必Ь.getString(var1, "cullface", "");
      return 弟l.byName(var2);
   }

   protected нн() {
   }

   protected int parseTintIndex(JsonObject var1) {
      return 必Ь.getInt(var1, "tintindex", -1);
   }
}
