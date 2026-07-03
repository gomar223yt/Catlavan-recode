package sg;

public class сЯ extends тЛ implements Ж弟 {
   9Ы SHAPE;

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   protected сЯ(щя$ф var1) {
      super(var1);
   }

   public static void зъ() {
      SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 13.0, 14.0);
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isIn(Еи.NYLIUM) || var1.isIn(Рщ.SOUL_SOIL) || super.isValidGround(var1, var2, var3);
   }

   @Override
   public щя$Л getOffsetType() {
      return щя$Л.XZ;
   }
}
