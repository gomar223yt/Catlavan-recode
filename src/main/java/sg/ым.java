package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

public class ым implements JsonDeserializer {
   static 0с ROTATION_DEFAULT;
   static 0с TRANSLATION_DEFAULT;
   static 0с SCALE_DEFAULT;

   private 0с parseVector(JsonObject var1, String var2, 0с var3) {
      if (!var1.has(var2)) {
         return var3;
      } else {
         JsonArray var4 = 必Ь.getJsonArray(var1, var2);
         if (var4.size() != 3) {
            throw new JsonParseException("Expected 3 " + var2 + " values, found: " + var4.size());
         } else {
            float[] var5 = new float[3];

            for (int var6 = 0; var6 < var5.length; var6++) {
               var5[var6] = 必Ь.getFloat(var4.get(var6), var2 + "[" + var6 + "]");
            }

            return new 0с(var5[0], var5[1], var5[2]);
         }
      }
   }

   public static void 必Л() {
      ROTATION_DEFAULT = new 0с(0.0F, 0.0F, 0.0F);
      TRANSLATION_DEFAULT = new 0с(0.0F, 0.0F, 0.0F);
      SCALE_DEFAULT = new 0с(1.0F, 1.0F, 1.0F);
   }

   protected ым() {
   }

   public вИ deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      0с var5 = this.parseVector(var4, "rotation", ROTATION_DEFAULT);
      0с var6 = this.parseVector(var4, "translation", TRANSLATION_DEFAULT);
      var6.mul(0.0625F);
      var6.clamp(-5.0F, 5.0F);
      0с var7 = this.parseVector(var4, "scale", SCALE_DEFAULT);
      var7.clamp(-4.0F, 4.0F);
      return new вИ(var5, var6, var7);
   }
}
