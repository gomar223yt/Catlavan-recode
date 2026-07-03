package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import org.apache.commons.lang3.Validate;

public class 5Б implements Шй {
   public ТГ deserialize(JsonObject var1) {
      ArrayList var2 = Lists.newArrayList();
      int var3 = 必Ь.getInt(var1, "frametime", 1);
      if (var3 != 1) {
         Validate.inclusiveBetween(1L, 2147483647L, (long)var3, "Invalid default frame time");
      }

      if (var1.has("frames")) {
         JsonArray var4 = 必Ь.getJsonArray(var1, "frames");

         for (int var5 = 0; var5 < var4.size(); var5++) {
            JsonElement var6 = var4.get(var5);
            Ух var7 = this.parseAnimationFrame(var5, var6);
            if (var7 != null) {
               var2.add(var7);
            }
         }
      }

      int var8 = 必Ь.getInt(var1, "width", -1);
      int var9 = 必Ь.getInt(var1, "height", -1);
      if (var8 != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, (long)var8, "Invalid width");
      }

      if (var9 != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, (long)var9, "Invalid height");
      }

      boolean var10 = 必Ь.getBoolean(var1, "interpolate", false);
      return new ТГ(var2, var8, var9, var3, var10);
   }

   private Ух parseAnimationFrame(int var1, JsonElement var2) {
      if (var2.isJsonPrimitive()) {
         return new Ух(必Ь.getInt(var2, "frames[" + var1 + "]"));
      } else if (var2.isJsonObject()) {
         JsonObject var3 = 必Ь.getJsonObject(var2, "frames[" + var1 + "]");
         int var4 = 必Ь.getInt(var3, "time", -1);
         if (var3.has("time")) {
            Validate.inclusiveBetween(1L, 2147483647L, (long)var4, "Invalid frame time");
         }

         int var5 = 必Ь.getInt(var3, "index");
         Validate.inclusiveBetween(0L, 2147483647L, (long)var5, "Invalid frame index");
         return new Ух(var5, var4);
      } else {
         return null;
      }
   }

   @Override
   public String getSectionName() {
      return "animation";
   }
}
