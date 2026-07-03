package sg;

import java.util.Random;

public class Уя extends Лм implements Ж弟 {
   static 9Ы SHAPE;

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 == 弟l.UP && var3.isIn(Рщ.WATER)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 20);
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void М4() {
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      Гю.placeBubbleColumn(var2, var3.up(), false);
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3) {
      return OЯ.fullCube();
   }

   @Override
   public 9Ы getRayTraceShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return OЯ.fullCube();
   }

   public Уя(щя$ф var1) {
      super(var1);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      var2.getPendingBlockTicks().scheduleTick(var3, this, 20);
   }
}
