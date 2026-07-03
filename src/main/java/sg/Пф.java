package sg;

import com.google.gson.JsonObject;

public class Пф implements дб {
   public void write(弟O var1, 6д var2) {
      byte var3 = 0;
      if (var1.single) {
         var3 = (byte)(var3 | 1);
      }

      if (var1.playersOnly) {
         var3 = (byte)(var3 | 2);
      }

      var2.writeByte(var3);
   }

   public void write(弟O var1, JsonObject var2) {
      var2.addProperty("amount", var1.single ? "single" : "multiple");
      var2.addProperty("type", var1.playersOnly ? "players" : "entities");
   }

   public 弟O read(6д var1) {
      byte var2 = var1.readByte();
      return new 弟O((var2 & 1) != 0, (var2 & 2) != 0);
   }
}
