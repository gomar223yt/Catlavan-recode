package sg;

public class ПЕ extends ТК implements Ж弟 {
   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return shouldLightSoulFire(var2.getBlockState(var3.down()).getBlock());
   }

   public static boolean shouldLightSoulFire(Лм var0) {
      return var0.isIn(Еи.SOUL_FIRE_BASE_BLOCKS);
   }

   @Override
   protected boolean canBurn(йщ var1) {
      return true;
   }

   public ПЕ(щя$ф var1) {
      super(var1, 2.0F);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return this.isValidPosition(var1, var4, var5) ? this.getDefaultState() : Рщ.AIR.getDefaultState();
   }
}
