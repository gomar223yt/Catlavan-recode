package sg;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.LongArgumentType;

public class Рч implements дб {
   public void write(LongArgumentType var1, JsonObject var2) {
      if (var1.getMinimum() != Long.MIN_VALUE) {
         var2.addProperty("min", var1.getMinimum());
      }

      if (var1.getMaximum() != Long.MAX_VALUE) {
         var2.addProperty("max", var1.getMaximum());
      }
   }

   public void write(LongArgumentType var1, 6д var2) {
      boolean var3 = var1.getMinimum() != Long.MIN_VALUE;
      boolean var4 = var1.getMaximum() != Long.MAX_VALUE;
      var2.writeByte(УЬ.minMaxFlags(var3, var4));
      if (var3) {
         var2.writeLong(var1.getMinimum());
      }

      if (var4) {
         var2.writeLong(var1.getMaximum());
      }
   }

   public LongArgumentType read(6д var1) {
      byte var2 = var1.readByte();
      long var3 = УЬ.hasMin(var2) ? var1.readLong() : Long.MIN_VALUE;
      long var5 = УЬ.hasMax(var2) ? var1.readLong() : Long.MAX_VALUE;
      return LongArgumentType.longArg(var3, var5);
   }
}
