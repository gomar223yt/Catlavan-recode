package sg;

import java.util.List;
import java.util.stream.Stream;

public abstract class ГЫ extends яЮ {
   ГЫ groupLeader;
   int groupSize = 1;
   Вг world;
   Ря goalSelector;

   @Override
   public int getMaxSpawnedInChunk() {
      return this.getMaxGroupSize();
   }

   public boolean inRangeOfGroupLeader() {
      return this.getDistanceSq(this.groupLeader) <= 121.0;
   }

   public ГЫ func_212803_a(ГЫ var1) {
      this.groupLeader = var1;
      var1.increaseGroupSize();
      return var1;
   }

   private void decreaseGroupSize() {
      this.groupSize--;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.isGroupLeader() && this.world.rand.nextInt(200) == 1) {
         List var1 = this.world.getEntitiesWithinAABB(this.getClass(), this.getBoundingBox().grow(8.0, 8.0, 8.0));
         if (var1.size() <= 1) {
            this.groupSize = 1;
         }
      }
   }

   public boolean isGroupLeader() {
      return this.groupSize > 1;
   }

   public int getMaxGroupSize() {
      return super.getMaxSpawnedInChunk();
   }

   public void moveToGroupLeader() {
      if (this.hasGroupLeader()) {
         this.getNavigator().tryMoveToEntityLiving(this.groupLeader, 1.0);
      }
   }

   public boolean canGroupGrow() {
      return this.isGroupLeader() && this.groupSize < this.getMaxGroupSize();
   }

   public ГЫ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected boolean func_212800_dy() {
      return !this.hasGroupLeader();
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(5, new Ид(this));
   }

   public boolean hasGroupLeader() {
      return this.groupLeader != null && this.groupLeader.isAlive();
   }

   private void increaseGroupSize() {
      this.groupSize++;
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
      if (var4 == null) {
         var4 = new вЕ(this);
      } else {
         this.func_212803_a(((вЕ)var4).groupLeader);
      }

      return (бс)var4;
   }

   public void func_212810_a(Stream var1) {
      var1.limit((long)(this.getMaxGroupSize() - this.groupSize)).filter(var1x -> var1x != this).forEach(var1x -> var1x.func_212803_a(this));
   }

   public void leaveGroup() {
      this.groupLeader.decreaseGroupSize();
      this.groupLeader = null;
   }
}
