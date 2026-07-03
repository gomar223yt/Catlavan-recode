package sg;

import java.util.Random;

public class 06 extends Лм implements Ж弟 {
   static 9Ы SHAPE;

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      6А.turnToDirt(var1, var2, var3);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      йщ var4 = var2.getBlockState(var3.up());
      return !var4.getMaterial().isSolid() || var4.getBlock() instanceof ОГ;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 == 弟l.UP && !var1.isValidPosition(var4, var5)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   protected _6/* $VF was: 06*/(щя$ф var1) {
      super(var1);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return !this.getDefaultState().isValidPosition(var1.getWorld(), var1.getPos())
         ? Лм.nudgeEntitiesWithNewState(this.getDefaultState(), Рщ.DIRT.getDefaultState(), var1.getWorld(), var1.getPos())
         : super.getStateForPlacement(var1);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return true;
   }

   public static void Г0() {
      SHAPE = 6А.SHAPE;
   }
}
