package sg;

class нм extends Эс {
   _Г cat;
   М3 temptingPlayer;
   Гл creature;
   М3 closestPlayer;

   @Override
   public boolean shouldExecute() {
      return super.shouldExecute() && !this.cat.isTamed();
   }

   public нм(_Г var1, double var2, Чш var4, boolean var5) {
      super(var1, var2, var4, var5);
      this.cat = var1;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.temptingPlayer == null && this.creature.getRNG().nextInt(600) == 0) {
         this.temptingPlayer = this.closestPlayer;
      } else if (this.creature.getRNG().nextInt(500) == 0) {
         this.temptingPlayer = null;
      }
   }

   @Override
   protected boolean isScaredByPlayerMovement() {
      return this.temptingPlayer != null && this.temptingPlayer.equals(this.closestPlayer) ? false : super.isScaredByPlayerMovement();
   }
}
