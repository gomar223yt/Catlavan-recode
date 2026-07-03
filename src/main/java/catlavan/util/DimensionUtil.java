package catlavan.util;

import java.util.function.BiConsumer;
import sg.Вг;
import sg.мд;

public class DimensionUtil implements BiConsumer {
   public static boolean isEnd(Вг var0) {
      return var0.getDimensionKey() == Вг.THE_END;
   }

   public static boolean isNether(Вг var0) {
      return var0.getDimensionKey() == Вг.THE_NETHER;
   }

   public static int getDimensionOrdinal(Вг var0) {
      return var0 == null ? 0 : getDimensionKeyOrdinal(var0.getDimensionKey());
   }

   public static int getDimensionKeyOrdinal(мд var0) {
      if (var0 == Вг.THE_NETHER) {
         return -1;
      } else if (var0 == Вг.OVERWORLD) {
         return 0;
      } else {
         return var0 == Вг.THE_END ? 1 : 0;
      }
   }

   public static boolean isOverworld(Вг var0) {
      мд var1 = var0.getDimensionKey();
      return getDimensionKeyOrdinal(var1) == 0;
   }
}
