package sg;

public class Ыц implements Ъи {
   static Ъи GRASS_COLOR;
   static Ъи FOLIAGE_COLOR;
   Ъи WATER_COLOR;

   private static int getBlockColor(В8 var0, цМ var1, Ъи var2) {
      return var0.getBlockColor(var1, var2);
   }

   public static void аl() {
      GRASS_COLOR = 1У::getGrassColor;
      FOLIAGE_COLOR = (var0, var1, var3) -> var0.getFoliageColor();
      WATER_COLOR = (var0, var1, var3) -> var0.getWaterColor();
   }

   public static int getWaterColor(В8 var0, цМ var1) {
      return getBlockColor(var0, var1, WATER_COLOR);
   }

   public static int getFoliageColor(В8 var0, цМ var1) {
      return getBlockColor(var0, var1, FOLIAGE_COLOR);
   }

   public static int getGrassColor(В8 var0, цМ var1) {
      return getBlockColor(var0, var1, GRASS_COLOR);
   }
}
