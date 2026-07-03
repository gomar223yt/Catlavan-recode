package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.Validate;

public class ВВ implements JsonDeserializer {
   public 1э deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "entry");
      boolean var5 = 必Ь.getBoolean(var4, "replace", false);
      String var6 = 必Ь.getString(var4, "subtitle", (String)null);
      List var7 = this.deserializeSounds(var4);
      return new 1э(var7, var5, var6);
   }

   private еБ deserializeType(JsonObject var1, еБ var2) {
      еБ var3 = var2;
      if (var1.has("type")) {
         var3 = еБ.getByName(必Ь.getString(var1, "type"));
         Validate.notNull(var3, "Invalid type", new Object[0]);
      }

      return var3;
   }

   private ой deserializeSound(JsonObject var1) {
      String var2 = 必Ь.getString(var1, "name");
      еБ var3 = this.deserializeType(var1, еБ.FILE);
      float var4 = 必Ь.getFloat(var1, "volume", 1.0F);
      Validate.isTrue(var4 > 0.0F, "Invalid volume", new Object[0]);
      float var5 = 必Ь.getFloat(var1, "pitch", 1.0F);
      Validate.isTrue(var5 > 0.0F, "Invalid pitch", new Object[0]);
      int var6 = 必Ь.getInt(var1, "weight", 1);
      Validate.isTrue(var6 > 0, "Invalid weight", new Object[0]);
      boolean var7 = 必Ь.getBoolean(var1, "preload", false);
      boolean var8 = 必Ь.getBoolean(var1, "stream", false);
      int var9 = 必Ь.getInt(var1, "attenuation_distance", 16);
      return new ой(var2, var4, var5, var6, var3, var8, var7, var9);
   }

   private List deserializeSounds(JsonObject var1) {
      ArrayList var2 = Lists.newArrayList();
      if (var1.has("sounds")) {
         JsonArray var3 = 必Ь.getJsonArray(var1, "sounds");

         for (int var4 = 0; var4 < var3.size(); var4++) {
            JsonElement var5 = var3.get(var4);
            if (必Ь.isString(var5)) {
               String var6 = 必Ь.getString(var5, "sound");
               var2.add(new ой(var6, 1.0F, 1.0F, 1, еБ.FILE, false, false, 16));
            } else {
               var2.add(this.deserializeSound(必Ь.getJsonObject(var5, "sound")));
            }
         }
      }

      return var2;
   }
}
