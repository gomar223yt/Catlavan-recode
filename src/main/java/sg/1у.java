package sg;

public abstract class 1у extends 0Ф {
   boolean onGround;
   Вг world;

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   @Override
   public boolean isOnLadder() {
      return false;
   }

   protected _у/* $VF was: 1у*/(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void updateFallState(double var1, boolean var3, йщ var4, цМ var5) {
   }

   @Override
   public void travel(Ды var1) {
      if (this.isInWater()) {
         this.moveRelative(0.02F, var1);
         this.move(弟А.SELF, this.getMotion());
         this.setMotion(this.getMotion().scale(0.8F));
      } else if (this.isInLava()) {
         this.moveRelative(0.02F, var1);
         this.move(弟А.SELF, this.getMotion());
         this.setMotion(this.getMotion().scale(0.5));
      } else {
         float var2 = 0.91F;
         if (this.onGround) {
            var2 = this.world.getBlockState(new цМ(this.getPosX(), this.getPosY() - 1.0, this.getPosZ())).getBlock().getSlipperiness() * 0.91F;
         }

         float var3 = 0.16277137F / (var2 * var2 * var2);
         var2 = 0.91F;
         if (this.onGround) {
            var2 = this.world.getBlockState(new цМ(this.getPosX(), this.getPosY() - 1.0, this.getPosZ())).getBlock().getSlipperiness() * 0.91F;
         }

         this.moveRelative(this.onGround ? 0.1F * var3 : 0.02F, var1);
         this.move(弟А.SELF, this.getMotion());
         this.setMotion(this.getMotion().scale((double)var2));
      }

      this.func_233629_a_(this, false);
   }
}
