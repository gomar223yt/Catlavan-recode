package sg;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.IntegerArgumentType;

public class 8Л implements дб {
   public IntegerArgumentType read(6д var1) {
      byte var2 = var1.readByte();
      int var3 = УЬ.hasMin(var2) ? var1.readInt() : Integer.MIN_VALUE;
      int var4 = УЬ.hasMax(var2) ? var1.readInt() : Integer.MAX_VALUE;
      return IntegerArgumentType.integer(var3, var4);
   }

   public void write(IntegerArgumentType var1, JsonObject var2) {
      if (var1.getMinimum() != Integer.MIN_VALUE) {
         var2.addProperty("min", var1.getMinimum());
      }

      if (var1.getMaximum() != Integer.MAX_VALUE) {
         var2.addProperty("max", var1.getMaximum());
      }
   }

   public void write(IntegerArgumentType var1, 6д var2) {
      boolean var3 = var1.getMinimum() != Integer.MIN_VALUE;
      boolean var4 = var1.getMaximum() != Integer.MAX_VALUE;
      var2.writeByte(УЬ.minMaxFlags(var3, var4));
      if (var3) {
         var2.writeInt(var1.getMinimum());
      }

      if (var4) {
         var2.writeInt(var1.getMaximum());
      }
   }
}
