package sg;

public class 弟Н extends тЛ implements Ж弟 {
   9Ы SHAPE;

   @Override
   public щя$Л getOffsetType() {
      return щя$Л.XZ;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isIn(Еи.NYLIUM) || var1.isIn(Рщ.SOUL_SOIL) || super.isValidGround(var1, var2, var3);
   }

   public static void Йя() {
      SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 3.0, 14.0);
   }

   public 弟Н(щя$ф var1) {
      super(var1);
   }
}
