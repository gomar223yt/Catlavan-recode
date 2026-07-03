package sg;

import java.util.Random;

public class Нй extends 衣7 {
   int experienceValue = 10;
   Random rand;
   Ря goalSelector;
   Ря targetSelector;
   ЬЖ wololoTarget;

   public Нй(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public бВ getRaidLossSound() {
      return фы.ENTITY_EVOKER_CELEBRATE;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_EVOKER_HURT;
   }

   public static 西0$西 func_234289_eI_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.5)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 12.0)
         .createMutableAttribute(Эч.MAX_HEALTH, 24.0);
   }

   @Override
   protected void registerData() {
      super.registerData();
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_EVOKER_DEATH;
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new УЙ(this));
      this.goalSelector.addGoal(2, new Ки(this, М3.class, 8.0F, 0.6, 1.0));
      this.goalSelector.addGoal(4, new 5诶(this));
      this.goalSelector.addGoal(5, new ем(this));
      this.goalSelector.addGoal(6, new б3(this));
      this.goalSelector.addGoal(8, new ЮЬ(this, 0.6));
      this.goalSelector.addGoal(9, new ЖЛ(this, М3.class, 3.0F, 1.0F));
      this.goalSelector.addGoal(10, new ЖЛ(this, 0Ф.class, 8.0F));
      this.targetSelector.addGoal(1, new Зщ(this, ьЧ.class).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true).setUnseenMemoryTicks(300));
      this.targetSelector.addGoal(3, new 西Н(this, ЭЧ.class, false).setUnseenMemoryTicks(300));
      this.targetSelector.addGoal(3, new 西Н(this, ПП.class, false));
   }

   @Override
   public boolean isOnSameTeam(ЪЮ var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (super.isOnSameTeam(var1)) {
         return true;
      } else if (var1 instanceof кш) {
         return this.isOnSameTeam(((кш)var1).getOwner());
      } else {
         return var1 instanceof ск && ((ск)var1).getCreatureAttribute() == lе.ILLAGER ? this.getTeam() == null && var1.getTeam() == null : false;
      }
   }

   @Override
   protected бВ getSpellSound() {
      return фы.ENTITY_EVOKER_CAST_SPELL;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
   }

   private ЬЖ getWololoTarget() {
      return this.wololoTarget;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_EVOKER_AMBIENT;
   }

   @Override
   public void applyWaveBonus(int var1, boolean var2) {
   }

   @Override
   protected void updateAITasks() {
      super.updateAITasks();
   }

   private void setWololoTarget(ЬЖ var1) {
      this.wololoTarget = var1;
   }
}
