package sg;

public class кЙ extends Лм implements Ж弟 {
   static 9Ы SHAPE;
   лЗ color;

   public static void Хт() {
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
   }

   public лЗ getColor() {
      return this.color;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return !var2.isAirBlock(var3.down());
   }

   protected кЙ(лЗ var1, щя$ф var2) {
      super(var2);
      this.color = var1;
   }
}
