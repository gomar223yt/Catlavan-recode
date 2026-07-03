package sg;

import java.util.Random;

public class 3Д extends Лм implements Ж弟 {
   Х5 particleData;
   static 9Ы SHAPE;

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      double var5 = (double)var3.getX() + 0.5;
      double var7 = (double)var3.getY() + 0.7;
      double var9 = (double)var3.getZ() + 0.5;
      var2.addParticle(ъН.SMOKE, var5, var7, var9, 0.0, 0.0, 0.0);
      var2.addParticle(this.particleData, var5, var7, var9, 0.0, 0.0, 0.0);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == 弟l.DOWN && !this.isValidPosition(var1, var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void _40/* $VF was: 440*/() {
      SHAPE = Лм.makeCuboidShape(6.0, 0.0, 6.0, 10.0, 10.0, 10.0);
   }

   protected _Д/* $VF was: 3Д*/(щя$ф var1, Х5 var2) {
      super(var1);
      this.particleData = var2;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return hasEnoughSolidSide(var2, var3.down(), 弟l.UP);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }
}
