package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public class хч implements JsonDeserializer {
   protected хч() {
   }

   private 0с deserializeVec3f(JsonObject var1, String var2) {
      JsonArray var3 = 必Ь.getJsonArray(var1, var2);
      if (var3.size() != 3) {
         throw new JsonParseException("Expected 3 " + var2 + " values, found: " + var3.size());
      } else {
         float[] var4 = new float[3];

         for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = 必Ь.getFloat(var3.get(var5), var2 + "[" + var5 + "]");
         }

         return new 0с(var4[0], var4[1], var4[2]);
      }
   }

   private 弟l$ы parseAxis(JsonObject var1) {
      String var2 = 必Ь.getString(var1, "axis");
      弟l$ы var3 = 弟l$ы.byName(var2.toLowerCase(Locale.ROOT));
      if (var3 == null) {
         throw new JsonParseException("Invalid rotation axis: " + var2);
      } else {
         return var3;
      }
   }

   private 弟l parseEnumFacing(String var1) {
      弟l var2 = 弟l.byName(var1);
      if (var2 == null) {
         throw new JsonParseException("Unknown facing: " + var1);
      } else {
         return var2;
      }
   }

   private 0с validateToVector(JsonObject var1) {
      0с var2 = this.deserializeVec3f(var1, "to");
      if (!(var2.getX() < -16.0F)
         && !(var2.getY() < -16.0F)
         && !(var2.getZ() < -16.0F)
         && !(var2.getX() > 32.0F)
         && !(var2.getY() > 32.0F)
         && !(var2.getZ() > 32.0F)) {
         return var2;
      } else {
         throw new JsonParseException("'to' specifier exceeds the allowed boundaries: " + var2);
      }
   }

   private Map parseFacesCheck(JsonDeserializationContext var1, JsonObject var2) {
      Map var3 = this.parseFaces(var1, var2);
      if (var3.isEmpty()) {
         throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
      } else {
         return var3;
      }
   }

   private бЭ parseRotation(JsonObject var1) {
      бЭ var2 = null;
      if (var1.has("rotation")) {
         JsonObject var3 = 必Ь.getJsonObject(var1, "rotation");
         0с var4 = this.deserializeVec3f(var3, "origin");
         var4.mul(0.0625F);
         弟l$ы var5 = this.parseAxis(var3);
         float var6 = this.parseAngle(var3);
         boolean var7 = 必Ь.getBoolean(var3, "rescale", false);
         var2 = new бЭ(var4, var5, var6, var7);
      }

      return var2;
   }

   private 0с validateFromVector(JsonObject var1) {
      0с var2 = this.deserializeVec3f(var1, "from");
      if (!(var2.getX() < -16.0F)
         && !(var2.getY() < -16.0F)
         && !(var2.getZ() < -16.0F)
         && !(var2.getX() > 32.0F)
         && !(var2.getY() > 32.0F)
         && !(var2.getZ() > 32.0F)) {
         return var2;
      } else {
         throw new JsonParseException("'from' specifier exceeds the allowed boundaries: " + var2);
      }
   }

   public ья deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      0с var5 = this.validateFromVector(var4);
      0с var6 = this.validateToVector(var4);
      бЭ var7 = this.parseRotation(var4);
      Map var8 = this.parseFacesCheck(var3, var4);
      if (var4.has("shade") && !必Ь.isBoolean(var4, "shade")) {
         throw new JsonParseException("Expected shade to be a Boolean");
      } else {
         boolean var9 = 必Ь.getBoolean(var4, "shade", true);
         return new ья(var5, var6, var8, var7, var9);
      }
   }

   private float parseAngle(JsonObject var1) {
      float var2 = 必Ь.getFloat(var1, "angle");
      if (var2 != 0.0F && УХ.abs(var2) != 22.5F && УХ.abs(var2) != 45.0F) {
         throw new JsonParseException("Invalid rotation " + var2 + " found, only -45/-22.5/0/22.5/45 allowed");
      } else {
         return var2;
      }
   }

   private Map parseFaces(JsonDeserializationContext var1, JsonObject var2) {
      EnumMap var3 = Maps.newEnumMap(弟l.class);
      JsonObject var4 = 必Ь.getJsonObject(var2, "faces");

      for (Entry var6 : var4.entrySet()) {
         弟l var7 = this.parseEnumFacing((String)var6.getKey());
         var3.put(var7, (сл)var1.deserialize((JsonElement)var6.getValue(), сл.class));
      }

      return var3;
   }
}
