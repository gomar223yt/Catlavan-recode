package sg;

import com.google.gson.JsonDeserializer;

public class Юд implements JsonDeserializer {
   public static int[] loadColors(Йу var0, до var1) {
      Ьо var3 = var0.getResource(var1);
      Н3 var4 = Н3.read(var3.getInputStream());
      int[] var2 = var4.makePixelArray();
      if (var4 != null) {
         var4.close();
      }

      if (var3 != null) {
         var3.close();
      }

      return var2;
   }
}
