package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import org.apache.commons.lang3.ArrayUtils;

public class вЖ$西 implements JsonSerializer, JsonDeserializer {
   public JsonElement serialize(вЖ var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var4.add("rolls", ыК.serialize(var1.rolls, var3));
      var4.add("entries", var3.serialize(var1.lootEntries));
      if (var1.bonusRolls.getMin() != 0.0F && var1.bonusRolls.getMax() != 0.0F) {
         var4.add("bonus_rolls", var3.serialize(var1.bonusRolls));
      }

      if (!ArrayUtils.isEmpty(var1.conditions)) {
         var4.add("conditions", var3.serialize(var1.conditions));
      }

      if (!ArrayUtils.isEmpty(var1.functions)) {
         var4.add("functions", var3.serialize(var1.functions));
      }

      return var4;
   }

   public вЖ deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "loot pool");
      пЯ[] var5 = (пЯ[])必Ь.deserializeClass(var4, "entries", var3, пЯ[].class);
      _Ъ[] var6 = (_Ъ[])必Ь.deserializeClass(var4, "conditions", new _Ъ[0], var3, _Ъ[].class);
      Р西[] var7 = (Р西[])必Ь.deserializeClass(var4, "functions", new Р西[0], var3, Р西[].class);
      ь5 var8 = ыК.deserialize(var4.get("rolls"), var3);
      _С var9 = (_С)必Ь.deserializeClass(var4, "bonus_rolls", new _С(0.0F, 0.0F), var3, _С.class);
      return new вЖ(var5, var6, var7, var8, var9);
   }
}
