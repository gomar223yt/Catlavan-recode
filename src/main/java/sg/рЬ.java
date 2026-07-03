package sg;

public abstract class рЬ extends Лм implements Ж弟 {
   static ОП HORIZONTAL_FACING;

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(HORIZONTAL_FACING)));
   }

   protected рЬ(щя$ф var1) {
      super(var1);
   }

   public static void оП() {
      HORIZONTAL_FACING = Бм.HORIZONTAL_FACING;
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(HORIZONTAL_FACING, var2.rotate((弟l)var1.get(HORIZONTAL_FACING)));
   }
}
