package sg;

public class Пи extends Щг {
   int despawnDelay = 47999;
   Ря goalSelector;
   Ря targetSelector;
   Вг world;

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("DespawnDelay", this.despawnDelay);
   }

   private boolean isLeashedToStranger() {
      return this.getLeashed() && !this.isLeashedToTrader();
   }

   public Пи(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(1, new у0(this, 2.0));
      this.targetSelector.addGoal(1, new кс(this, this));
   }

   @Override
   public boolean isTraderLlama() {
      return true;
   }

   private void tryDespawn() {
      if (this.canDespawn()) {
         this.despawnDelay = this.isLeashedToTrader() ? ((Юг)this.getLeashHolder()).getDespawnDelay() - 1 : this.despawnDelay - 1;
         if (this.despawnDelay <= 0) {
            this.clearLeashed(true, false);
            this.remove();
         }
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("DespawnDelay", 99)) {
         this.despawnDelay = var1.getInt("DespawnDelay");
      }
   }

   private boolean canDespawn() {
      return !this.isTame() && !this.isLeashedToStranger() && !this.isOnePlayerRiding();
   }

   private boolean isLeashedToTrader() {
      return this.getLeashHolder() instanceof Юг;
   }

   @Override
   protected Щг createChild() {
      return (Щг)1Х.TRADER_LLAMA.create(this.world);
   }

   @Override
   protected void mountTo(М3 var1) {
      ЪЮ var2 = this.getLeashHolder();
      if (!(var2 instanceof Юг)) {
         super.mountTo(var1);
      }
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (!this.world.isRemote) {
         this.tryDespawn();
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      if (var3 == Ар.EVENT) {
         this.setGrowingAge(0);
      }

      if (var4 == null) {
         var4 = new ВЖ(false);
      }

      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }
}
