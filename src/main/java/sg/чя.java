package sg;

import com.google.gson.JsonObject;

public class чя implements дб {
   public void write(Ши var1, JsonObject var2) {
      var2.addProperty("amount", var1.allowMultiple ? "multiple" : "single");
   }

   public Ши read(6д var1) {
      byte var2 = var1.readByte();
      boolean var3 = (var2 & 1) != 0;
      return new Ши(var3);
   }

   public void write(Ши var1, 6д var2) {
      byte var3 = 0;
      if (var1.allowMultiple) {
         var3 = (byte)(var3 | 1);
      }

      var2.writeByte(var3);
   }
}
