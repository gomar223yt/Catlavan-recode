package sg;

import java.util.Random;
import sg.ЮИ.西;

public abstract class ЮИ extends ЗO {
   Random rand;
   boolean patrolLeader;
   boolean patrolling;
   цМ patrolTarget;
   Ря goalSelector;

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      if (var3 != Ар.PATROL && var3 != Ар.EVENT && var3 != Ар.STRUCTURE && this.rand.nextFloat() < 0.06F && this.canBeLeader()) {
         this.patrolLeader = true;
      }

      if (this.isLeader()) {
         this.setItemStackToSlot(м2.HEAD, 2Е.createIllagerBanner());
         this.setDropChance(м2.HEAD, 2.0F);
      }

      if (var3 == Ар.PATROL) {
         this.patrolling = true;
      }

      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   public void setPatrolTarget(цМ var1) {
      this.patrolTarget = var1;
      this.patrolling = true;
   }

   public цМ getPatrolTarget() {
      return this.patrolTarget;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("PatrolTarget")) {
         this.patrolTarget = ЦР.readBlockPos(var1.getCompound("PatrolTarget"));
      }

      this.patrolLeader = var1.getBoolean("PatrolLeader");
      this.patrolling = var1.getBoolean("Patrolling");
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.patrolTarget != null) {
         var1.put("PatrolTarget", ЦР.writeBlockPos(this.patrolTarget));
      }

      var1.putBoolean("PatrolLeader", this.patrolLeader);
      var1.putBoolean("Patrolling", this.patrolling);
   }

   public static boolean func_223330_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var1.getLightFor(ЮЦ.BLOCK, var3) > 8 ? false : canMonsterSpawn(var0, var1, var2, var3, var4);
   }

   protected ЮИ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   protected void setPatrolling(boolean var1) {
      this.patrolling = var1;
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(4, new 西(this, 0.7, 0.595));
   }

   @Override
   public boolean canDespawn(double var1) {
      return !this.patrolling || var1 > 16384.0;
   }

   public boolean isLeader() {
      return this.patrolLeader;
   }

   public void resetPatrolTarget() {
      this.patrolTarget = this.getPosition().add(-500 + this.rand.nextInt(1000), 0, -500 + this.rand.nextInt(1000));
      this.patrolling = true;
   }

   public boolean canBeLeader() {
      return true;
   }

   protected boolean isPatrolling() {
      return this.patrolling;
   }

   public boolean notInRaid() {
      return true;
   }

   public boolean hasPatrolTarget() {
      return this.patrolTarget != null;
   }

   @Override
   public double getYOffset() {
      return -0.45;
   }

   public void setLeader(boolean var1) {
      this.patrolLeader = var1;
      this.patrolling = true;
   }
}
