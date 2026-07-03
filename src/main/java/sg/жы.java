package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.Buffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;

public class жы implements си {
   Logger RANDOM;
   до file;
   float size;
   float oversample;
   float shiftX;
   float shiftY;
   String chars;

   public static void Тг() {
      RANDOM = LogManager.getLogger();
   }

   @Override
   public пЭ create(Йу var1) {
      Object var2 = null;
      Buffer var3 = null;
      Ьо var4 = var1.getResource(new до(this.file.getNamespace(), "font/" + this.file.getPath()));
      RANDOM.debug("Loading font {}", this.file);
      var2 = STBTTFontinfo.malloc();
      var3 = вO.readToBuffer(var4.getInputStream());
      var3.flip();
      RANDOM.debug("Reading font {}", this.file);
      if (!STBTruetype.stbtt_InitFont((STBTTFontinfo)var2, var3)) {
         throw new IOException("Invalid ttf");
      } else {
         яз var5 = new яз(var3, (STBTTFontinfo)var2, this.size, this.oversample, this.shiftX, this.shiftY, this.chars);
         if (var4 != null) {
            var4.close();
         }

         return var5;
      }
   }

   public static си deserialize(JsonObject var0) {
      float var1 = 0.0F;
      float var2 = 0.0F;
      if (var0.has("shift")) {
         JsonArray var3 = var0.getAsJsonArray("shift");
         if (var3.size() != 2) {
            throw new JsonParseException("Expected 2 elements in 'shift', found " + var3.size());
         }

         var1 = 必Ь.getFloat(var3.get(0), "shift[0]");
         var2 = 必Ь.getFloat(var3.get(1), "shift[1]");
      }

      StringBuilder var7 = new StringBuilder();
      if (var0.has("skip")) {
         JsonElement var4 = var0.get("skip");
         if (var4.isJsonArray()) {
            JsonArray var5 = 必Ь.getJsonArray(var4, "skip");

            for (int var6 = 0; var6 < var5.size(); var6++) {
               var7.append(必Ь.getString(var5.get(var6), "skip[" + var6 + "]"));
            }
         } else {
            var7.append(必Ь.getString(var4, "skip"));
         }
      }

      return new жы(new до(必Ь.getString(var0, "file")), 必Ь.getFloat(var0, "size", 11.0F), 必Ь.getFloat(var0, "oversample", 1.0F), var1, var2, var7.toString());
   }

   public жы(до var1, float var2, float var3, float var4, float var5, String var6) {
      this.file = var1;
      this.size = var2;
      this.oversample = var3;
      this.shiftX = var4;
      this.shiftY = var5;
      this.chars = var6;
   }
}
