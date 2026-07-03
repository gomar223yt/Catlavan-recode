package sg;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

public class УЬ implements дб {
   public static boolean hasMin(byte var0) {
      return (var0 & 1) != 0;
   }

   public static boolean hasMax(byte var0) {
      return (var0 & 2) != 0;
   }

   public static void registerArgumentTypes() {
      Б.register("brigadier:bool", BoolArgumentType.class, new Й_(BoolArgumentType::bool));
      Б.register("brigadier:float", FloatArgumentType.class, new 6э());
      Б.register("brigadier:double", DoubleArgumentType.class, new гХ());
      Б.register("brigadier:integer", IntegerArgumentType.class, new 8Л());
      Б.register("brigadier:long", LongArgumentType.class, new Рч());
      Б.register("brigadier:string", StringArgumentType.class, new оС());
   }

   public static byte minMaxFlags(boolean var0, boolean var1) {
      byte var2 = 0;
      if (var0) {
         var2 = (byte)(var2 | 1);
      }

      if (var1) {
         var2 = (byte)(var2 | 2);
      }

      return var2;
   }
}
