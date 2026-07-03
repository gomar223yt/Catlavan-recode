package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class 衣8$西 implements JsonDeserializer, JsonSerializer {
   private static 5Ж deserializeHoverEvent(JsonObject var0) {
      if (var0.has("hoverEvent")) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "hoverEvent");
         5Ж var2 = 5Ж.deserialize(var1);
         if (var2 != null && var2.getAction().shouldAllowInChat()) {
            return var2;
         }
      }

      return null;
   }

   private static г必 deserializeColor(JsonObject var0) {
      if (var0.has("color")) {
         String var1 = 必Ь.getString(var0, "color");
         return г必.fromHex(var1);
      } else {
         return null;
      }
   }

   public JsonElement serialize(衣8 var1, Type var2, JsonSerializationContext var3) {
      if (var1.isEmpty()) {
         return null;
      } else {
         JsonObject var4 = new JsonObject();
         if (var1.bold != null) {
            var4.addProperty("bold", var1.bold);
         }

         if (var1.italic != null) {
            var4.addProperty("italic", var1.italic);
         }

         if (var1.underlined != null) {
            var4.addProperty("underlined", var1.underlined);
         }

         if (var1.strikethrough != null) {
            var4.addProperty("strikethrough", var1.strikethrough);
         }

         if (var1.obfuscated != null) {
            var4.addProperty("obfuscated", var1.obfuscated);
         }

         if (var1.color != null) {
            var4.addProperty("color", var1.color.getName());
         }

         if (var1.insertion != null) {
            var4.add("insertion", var3.serialize(var1.insertion));
         }

         if (var1.clickEvent != null) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("action", var1.clickEvent.getAction().getCanonicalName());
            var5.addProperty("value", var1.clickEvent.getValue());
            var4.add("clickEvent", var5);
         }

         if (var1.hoverEvent != null) {
            var4.add("hoverEvent", var1.hoverEvent.serialize());
         }

         if (var1.fontId != null) {
            var4.addProperty("font", var1.fontId.toString());
         }

         return var4;
      }
   }

   private static Boolean deserializeBooleanValue(JsonObject var0, String var1) {
      return var0.has(var1) ? var0.get(var1).getAsBoolean() : null;
   }

   private static до deserializeFont(JsonObject var0) {
      if (var0.has("font")) {
         String var1 = 必Ь.getString(var0, "font");
         return new до(var1);
      } else {
         return null;
      }
   }

   private static Ню deserializeClickEvent(JsonObject var0) {
      if (var0.has("clickEvent")) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "clickEvent");
         String var2 = 必Ь.getString(var1, "action", (String)null);
         Ню$西 var3 = var2 == null ? null : Ню$西.getValueByCanonicalName(var2);
         String var4 = 必Ь.getString(var1, "value", (String)null);
         if (var3 != null && var4 != null && var3.shouldAllowInChat()) {
            return new Ню(var3, var4);
         }
      }

      return null;
   }

   public 衣8 deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (var1.isJsonObject()) {
         JsonObject var4 = var1.getAsJsonObject();
         if (var4 == null) {
            return null;
         } else {
            Boolean var5 = deserializeBooleanValue(var4, "bold");
            Boolean var6 = deserializeBooleanValue(var4, "italic");
            Boolean var7 = deserializeBooleanValue(var4, "underlined");
            Boolean var8 = deserializeBooleanValue(var4, "strikethrough");
            Boolean var9 = deserializeBooleanValue(var4, "obfuscated");
            г必 var10 = deserializeColor(var4);
            String var11 = deserializeInsertion(var4);
            Ню var12 = deserializeClickEvent(var4);
            5Ж var13 = deserializeHoverEvent(var4);
            до var14 = deserializeFont(var4);
            return new 衣8(var10, var5, var6, var7, var8, var9, var12, var13, var11, var14);
         }
      } else {
         return null;
      }
   }

   private static String deserializeInsertion(JsonObject var0) {
      return 必Ь.getString(var0, "insertion", (String)null);
   }
}
