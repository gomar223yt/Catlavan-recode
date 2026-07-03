package sg;

import com.google.gson.JsonObject;

public class ЖЙ implements си {
   до sizes;
   String template;

   @Override
   public пЭ create(Йу var1) {
      Ьо var2 = 西ж.getInstance().getResourceManager().getResource(this.sizes);
      byte[] var3 = new byte[65536];
      var2.getInputStream().read(var3);
      9Ю var4 = new 9Ю(var1, var3, this.template);
      if (var2 != null) {
         var2.close();
      }

      return var4;
   }

   public static си deserialize(JsonObject var0) {
      return new ЖЙ(new до(必Ь.getString(var0, "sizes")), 必Ь.getString(var0, "template"));
   }

   public ЖЙ(до var1, String var2) {
      this.sizes = var1;
      this.template = var2;
   }
}
