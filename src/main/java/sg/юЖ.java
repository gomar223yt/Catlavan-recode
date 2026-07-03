package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class юЖ implements Щм {
   lЫ criterionInstance;

   public юЖ(lЫ var1) {
      this.criterionInstance = var1;
   }

   public static Map criteriaFromNetwork(6д var0) {
      HashMap var1 = Maps.newHashMap();
      int var2 = var0.readVarInt();

      for (int var3 = 0; var3 < var2; var3++) {
         var1.put(var0.readString(32767), criterionFromNetwork(var0));
      }

      return var1;
   }

   public void serializeToNetwork(6д var1) {
   }

   public юЖ() {
      this.criterionInstance = null;
   }

   public static юЖ criterionFromNetwork(6д var0) {
      return new юЖ();
   }

   public static Map deserializeAll(JsonObject var0, 5м var1) {
      HashMap var2 = Maps.newHashMap();

      for (Entry var4 : var0.entrySet()) {
         var2.put((String)var4.getKey(), deserializeCriterion(必Ь.getJsonObject((JsonElement)var4.getValue(), "criterion"), var1));
      }

      return var2;
   }

   public static void serializeToNetwork(Map var0, 6д var1) {
      var1.writeVarInt(var0.size());

      for (Entry var3 : var0.entrySet()) {
         var1.writeString((String)var3.getKey());
         ((юЖ)var3.getValue()).serializeToNetwork(var1);
      }
   }

   public JsonElement serialize() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("trigger", this.criterionInstance.getId().toString());
      JsonObject var2 = this.criterionInstance.serialize(цЗ.field_235679_a_);
      if (var2.size() != 0) {
         var1.add("conditions", var2);
      }

      return var1;
   }

   public lЫ getCriterionInstance() {
      return this.criterionInstance;
   }

   public static юЖ deserializeCriterion(JsonObject var0, 5м var1) {
      до var2 = new до(必Ь.getString(var0, "trigger"));
      Щм var3 = Сl.get(var2);
      if (var3 == null) {
         throw new JsonSyntaxException("Invalid criterion trigger: " + var2);
      } else {
         lЫ var4 = var3.deserialize(必Ь.getJsonObject(var0, "conditions", new JsonObject()), var1);
         return new юЖ(var4);
      }
   }
}
