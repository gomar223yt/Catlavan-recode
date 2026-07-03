package sg;

public abstract class Гл extends 0Ф {
   Вг world;
   Ря goalSelector;

   public float getBlockPathWeight(цМ var1, да var2) {
      return 0.0F;
   }

   protected Гл(1Х var1, Вг var2) {
      super(var1, var2);
   }

   protected void onLeashDistance(float var1) {
   }

   @Override
   public boolean canSpawn(西Б var1, Ар var2) {
      return this.getBlockPathWeight(this.getPosition(), var1) >= 0.0F;
   }

   public boolean hasPath() {
      return !this.getNavigator().noPath();
   }

   @Override
   protected void updateLeashedState() {
      super.updateLeashedState();
      ЪЮ var1 = this.getLeashHolder();
      if (var1 != null && var1.world == this.world) {
         this.setHomePosAndDistance(var1.getPosition(), 5);
         float var2 = this.getDistance(var1);
         if (this instanceof Тм && ((Тм)this).isSleeping()) {
            if (var2 > 10.0F) {
               this.clearLeashed(true, true);
            }

            return;
         }

         this.onLeashDistance(var2);
         if (var2 > 10.0F) {
            this.clearLeashed(true, true);
            this.goalSelector.disableFlag(др$西.MOVE);
         } else if (var2 > 6.0F) {
            double var3 = (var1.getPosX() - this.getPosX()) / (double)var2;
            double var5 = (var1.getPosY() - this.getPosY()) / (double)var2;
            double var7 = (var1.getPosZ() - this.getPosZ()) / (double)var2;
            this.setMotion(
               this.getMotion().add(Math.copySign(var3 * var3 * 0.4, var3), Math.copySign(var5 * var5 * 0.4, var5), Math.copySign(var7 * var7 * 0.4, var7))
            );
         } else {
            this.goalSelector.enableFlag(др$西.MOVE);
            float var9 = 2.0F;
            Ды var4 = new Ды(var1.getPosX() - this.getPosX(), var1.getPosY() - this.getPosY(), var1.getPosZ() - this.getPosZ())
               .normalize()
               .scale((double)Math.max(var2 - 2.0F, 0.0F));
            this.getNavigator().tryMoveToXYZ(this.getPosX() + var4.x, this.getPosY() + var4.y, this.getPosZ() + var4.z, this.followLeashSpeed());
         }
      }
   }

   public float getBlockPathWeight(цМ var1) {
      return this.getBlockPathWeight(var1, this.world);
   }

   protected double followLeashSpeed() {
      return 1.0;
   }
}
