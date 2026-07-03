package sg;

public class йЧ extends ЗO {
   public йЧ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public float getBlockPathWeight(цМ var1, да var2) {
      return var2.getBrightness(var1) - 0.5F;
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 10.440001F;
   }

   public static 西0$西 func_234291_m_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 100.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.5)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 50.0);
   }
}
