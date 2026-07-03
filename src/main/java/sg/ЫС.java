package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Locale;

public class ЫС extends ЬЛ implements 弟5 {
   public 2ю deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      Гь var4 = func_237428_a_(var1);
      String var5 = var1.has("decoration") ? 必Ь.getString(var1, "decoration") : "mansion";
      цю var6 = 2ю.field_215910_a;
      var6 = цю.valueOf(var5.toUpperCase(Locale.ROOT));
      byte var7 = 必Ь.getByte(var1, "zoom", (byte)2);
      int var8 = 必Ь.getInt(var1, "search_radius", 50);
      boolean var9 = 必Ь.getBoolean(var1, "skip_existing_chunks", true);
      return new 2ю(var3, var4, var6, var7, var8, var9);
   }

   public void serialize(JsonObject var1, 2ю var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      if (!var2.destination.equals(2ю.field_237425_a_)) {
         var1.add("destination", var3.serialize(var2.destination.getStructureName()));
      }

      if (var2.decoration != 2ю.field_215910_a) {
         var1.add("decoration", var3.serialize(var2.decoration.toString().toLowerCase(Locale.ROOT)));
      }

      if (var2.zoom != 2) {
         var1.addProperty("zoom", var2.zoom);
      }

      if (var2.searchRadius != 50) {
         var1.addProperty("search_radius", var2.searchRadius);
      }

      if (!var2.skipExistingChunks) {
         var1.addProperty("skip_existing_chunks", var2.skipExistingChunks);
      }
   }

   private static Гь func_237428_a_(JsonObject var0) {
      if (var0.has("destination")) {
         String var1 = 必Ь.getString(var0, "destination");
         Гь var2 = (Гь)Гь.field_236365_a_.get(var1.toLowerCase(Locale.ROOT));
         if (var2 != null) {
            return var2;
         }
      }

      return 2ю.field_237425_a_;
   }
}
