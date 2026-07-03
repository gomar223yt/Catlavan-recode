package sg;

public class Лх extends ЕК implements Ж弟 {
   йщ solidifiedState;

   @Override
   public int getDustColor(йщ var1, O0 var2, цМ var3) {
      return var1.getMaterialColor(var2, var3).colorValue;
   }

   private static boolean isTouchingLiquid(O0 var0, цМ var1) {
      boolean var2 = false;
      цМ$Л var3 = var1.toMutable();

      for (弟l var7 : 弟l.values()) {
         йщ var8 = var0.getBlockState(var3);
         if (var7 != 弟l.DOWN || causesSolidify(var8)) {
            var3.setAndMove(var1, var7);
            var8 = var0.getBlockState(var3);
            if (causesSolidify(var8) && !var8.isSolidSide(var0, var1, var7.getOpposite())) {
               var2 = true;
               break;
            }
         }
      }

      return var2;
   }

   @Override
   public void onEndFalling(Вг var1, цМ var2, йщ var3, йщ var4, ЗК var5) {
      if (shouldSolidify(var1, var2, var4)) {
         var1.setBlockState(var2, this.solidifiedState, 3);
      }
   }

   public Лх(Лм var1, щя$ф var2) {
      super(var2);
      this.solidifiedState = var1.getDefaultState();
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return isTouchingLiquid(var4, var5) ? this.solidifiedState : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      return shouldSolidify(var2, var3, var4) ? this.solidifiedState : super.getStateForPlacement(var1);
   }

   private static boolean causesSolidify(йщ var0) {
      return var0.getFluidState().isTagged(оI.WATER);
   }

   private static boolean shouldSolidify(O0 var0, цМ var1, йщ var2) {
      return causesSolidify(var2) || isTouchingLiquid(var0, var1);
   }
}
