package sg;

public class Х2 extends тЛ implements Ж弟 {
   9Ы SHAPE;

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      Лм var4 = var1.getBlock();
      return var4 == Рщ.SAND
         || var4 == Рщ.RED_SAND
         || var4 == Рщ.TERRACOTTA
         || var4 == Рщ.WHITE_TERRACOTTA
         || var4 == Рщ.ORANGE_TERRACOTTA
         || var4 == Рщ.MAGENTA_TERRACOTTA
         || var4 == Рщ.LIGHT_BLUE_TERRACOTTA
         || var4 == Рщ.YELLOW_TERRACOTTA
         || var4 == Рщ.LIME_TERRACOTTA
         || var4 == Рщ.PINK_TERRACOTTA
         || var4 == Рщ.GRAY_TERRACOTTA
         || var4 == Рщ.LIGHT_GRAY_TERRACOTTA
         || var4 == Рщ.CYAN_TERRACOTTA
         || var4 == Рщ.PURPLE_TERRACOTTA
         || var4 == Рщ.BLUE_TERRACOTTA
         || var4 == Рщ.BROWN_TERRACOTTA
         || var4 == Рщ.GREEN_TERRACOTTA
         || var4 == Рщ.RED_TERRACOTTA
         || var4 == Рщ.BLACK_TERRACOTTA
         || var4 == Рщ.DIRT
         || var4 == Рщ.COARSE_DIRT
         || var4 == Рщ.PODZOL;
   }

   public static void П_() {
      SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 13.0, 14.0);
   }

   protected Х2(щя$ф var1) {
      super(var1);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }
}
