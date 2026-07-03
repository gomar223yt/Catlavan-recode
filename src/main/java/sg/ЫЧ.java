package sg;

public abstract class ЫЧ extends Гл {
   Вг world;

   @Override
   public boolean isNotColliding(да var1) {
      return var1.checkNoEntityCollision(this);
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.WATER;
   }

   protected void updateAir(int var1) {
      if (this.isAlive() && !this.isInWaterOrBubbleColumn()) {
         this.setAir(var1 - 1);
         if (this.getAir() == -20) {
            this.setAir(0);
            this.attackEntityFrom(ЪЭ.DROWN, 2.0F);
         }
      } else {
         this.setAir(300);
      }
   }

   @Override
   public boolean isPushedByWater() {
      return false;
   }

   protected ЫЧ(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.WATER, 0.0F);
   }

   @Override
   public boolean canBreatheUnderwater() {
      return true;
   }

   @Override
   protected int getExperiencePoints(М3 var1) {
      return 1 + this.world.rand.nextInt(3);
   }

   @Override
   public void baseTick() {
      int var1 = this.getAir();
      super.baseTick();
      this.updateAir(var1);
   }

   @Override
   public boolean canBeLeashedTo(М3 var1) {
      return false;
   }

   @Override
   public int getTalkInterval() {
      return 120;
   }
}
