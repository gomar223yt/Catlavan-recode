package sg;

public class тЛ extends Лм implements Ж弟 {
   boolean canCollide;

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return var4 == Бо.AIR && !this.canCollide ? true : super.allowsMovement(var1, var2, var3, var4);
   }

   @Override
   public boolean propagatesSkylightDown(йщ var1, O0 var2, цМ var3) {
      return var1.getFluidState().isEmpty();
   }

   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isIn(Рщ.GRASS_BLOCK) || var1.isIn(Рщ.DIRT) || var1.isIn(Рщ.COARSE_DIRT) || var1.isIn(Рщ.PODZOL) || var1.isIn(Рщ.FARMLAND);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      цМ var4 = var3.down();
      return this.isValidGround(var2.getBlockState(var4), var2, var4);
   }

   protected тЛ(щя$ф var1) {
      super(var1);
   }
}
