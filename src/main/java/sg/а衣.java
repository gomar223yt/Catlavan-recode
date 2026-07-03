package sg;

public abstract class а衣 extends Гл {
   @Override
   protected бВ getDeathSound() {
      return null;
   }

   @Override
   public int getTalkInterval() {
      return 120;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return null;
   }

   @Override
   protected бВ getAmbientSound() {
      return null;
   }

   protected а衣(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public boolean canDespawn(double var1) {
      return false;
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }
}
