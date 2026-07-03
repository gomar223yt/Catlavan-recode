package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

public class lЕ implements JsonDeserializer {
   protected lЕ() {
   }

   public кУ deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      вИ var5 = this.getTransform(var3, var4, "thirdperson_righthand");
      вИ var6 = this.getTransform(var3, var4, "thirdperson_lefthand");
      if (var6 == вИ.DEFAULT) {
         var6 = var5;
      }

      вИ var7 = this.getTransform(var3, var4, "firstperson_righthand");
      вИ var8 = this.getTransform(var3, var4, "firstperson_lefthand");
      if (var8 == вИ.DEFAULT) {
         var8 = var7;
      }

      вИ var9 = this.getTransform(var3, var4, "head");
      вИ var10 = this.getTransform(var3, var4, "gui");
      вИ var11 = this.getTransform(var3, var4, "ground");
      вИ var12 = this.getTransform(var3, var4, "fixed");
      return new кУ(var6, var5, var8, var7, var9, var10, var11, var12);
   }

   private вИ getTransform(JsonDeserializationContext var1, JsonObject var2, String var3) {
      return var2.has(var3) ? (вИ)var1.deserialize(var2.get(var3), вИ.class) : вИ.DEFAULT;
   }
}
