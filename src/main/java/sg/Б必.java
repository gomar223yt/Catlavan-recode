package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class Б必 implements JsonDeserializer {
   жэ containerHolder;

   public Йш deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      return new Йш(this.containerHolder.getStateContainer(), this.getSelectors(var3, var1.getAsJsonArray()));
   }

   private List getSelectors(JsonDeserializationContext var1, JsonArray var2) {
      ArrayList var3 = Lists.newArrayList();

      for (JsonElement var5 : var2) {
         var3.add((IЬ)var1.deserialize(var5, IЬ.class));
      }

      return var3;
   }

   public Б必(жэ var1) {
      this.containerHolder = var1;
   }
}
