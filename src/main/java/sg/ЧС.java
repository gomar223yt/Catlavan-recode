package sg;

public class ЧС extends Лм implements Ж弟 {
   static ъо SNOWY;
   4ч stateContainer;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = var1.getWorld().getBlockState(var1.getPos().up());
      return (йщ)this.getDefaultState().with(SNOWY, Boolean.valueOf(var2.isIn(Рщ.SNOW_BLOCK) || var2.isIn(Рщ.SNOW)));
   }

   public static void ыП_() {
      SNOWY = Бм.SNOWY;
   }

   protected ЧС(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(SNOWY, Boolean.valueOf(false)));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 != 弟l.UP
         ? super.updatePostPlacement(var1, var2, var3, var4, var5, var6)
         : (йщ)var1.with(SNOWY, Boolean.valueOf(var3.isIn(Рщ.SNOW_BLOCK) || var3.isIn(Рщ.SNOW)));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(SNOWY);
   }
}
