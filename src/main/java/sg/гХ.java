package sg;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class гХ implements дб {
   public void write(DoubleArgumentType var1, 6д var2) {
      boolean var3 = var1.getMinimum() != -Double.MAX_VALUE;
      boolean var4 = var1.getMaximum() != Double.MAX_VALUE;
      var2.writeByte(УЬ.minMaxFlags(var3, var4));
      if (var3) {
         var2.writeDouble(var1.getMinimum());
      }

      if (var4) {
         var2.writeDouble(var1.getMaximum());
      }
   }

   public void write(DoubleArgumentType var1, JsonObject var2) {
      if (var1.getMinimum() != -Double.MAX_VALUE) {
         var2.addProperty("min", var1.getMinimum());
      }

      if (var1.getMaximum() != Double.MAX_VALUE) {
         var2.addProperty("max", var1.getMaximum());
      }
   }

   public DoubleArgumentType read(6д var1) {
      byte var2 = var1.readByte();
      double var3 = УЬ.hasMin(var2) ? var1.readDouble() : -Double.MAX_VALUE;
      double var5 = УЬ.hasMax(var2) ? var1.readDouble() : Double.MAX_VALUE;
      return DoubleArgumentType.doubleArg(var3, var5);
   }
}
