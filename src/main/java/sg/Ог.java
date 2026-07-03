package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

public class Ог implements JsonDeserializer {
   protected Уд parseModelRotation(JsonObject var1) {
      int var2 = 必Ь.getInt(var1, "x", 0);
      int var3 = 必Ь.getInt(var1, "y", 0);
      Уд var4 = Уд.getModelRotation(var2, var3);
      if (var4 == null) {
         throw new JsonParseException("Invalid BlockModelRotation x: " + var2 + ", y: " + var3);
      } else {
         return var4;
      }
   }

   private boolean parseUvLock(JsonObject var1) {
      return 必Ь.getBoolean(var1, "uvlock", false);
   }

   protected int parseWeight(JsonObject var1) {
      int var2 = 必Ь.getInt(var1, "weight", 1);
      if (var2 < 1) {
         throw new JsonParseException("Invalid weight " + var2 + " found, expected integer >= 1");
      } else {
         return var2;
      }
   }

   protected до getStringModel(JsonObject var1) {
      return new до(必Ь.getString(var1, "model"));
   }

   public УИ deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      до var5 = this.getStringModel(var4);
      Уд var6 = this.parseModelRotation(var4);
      boolean var7 = this.parseUvLock(var4);
      int var8 = this.parseWeight(var4);
      return new УИ(var5, var6.getRotation(), var7, var8);
   }
}
