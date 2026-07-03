package sg;

import java.util.Random;
import java.util.UUID;

public class Т2 extends ЭД {
   UUID field_234348_bx_;
   Ря goalSelector;
   Ря targetSelector;
   ЭШ field_234349_c_;
   Вг world;
   int ticksExisted;
   int recentlyHit;
   Ъ1 field_234346_bv_;
   Random rand;
   int field_234347_bw_;
   int field_234345_bu_;
   int field_241401_bA_;
   Ъ1 field_241403_bz_;
   UUID field_234344_b_;
   Ъ1 field_234350_d_;

   public UUID getAngerTarget() {
      return this.field_234348_bx_;
   }

   @Override
   protected void applyEntityAI() {
      this.goalSelector.addGoal(2, new 弟с(this, 1.0, false));
      this.goalSelector.addGoal(7, new мэ(this, 1.0));
      this.targetSelector.addGoal(1, new Зщ(this).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, 10, true, false, this::func_233680_b_));
      this.targetSelector.addGoal(3, new Аш(this, true));
   }

   public void setAngerTarget(UUID var1) {
      this.field_234348_bx_ = var1;
   }

   @Override
   protected void updateAITasks() {
      лр var1 = this.getAttribute(Эч.MOVEMENT_SPEED);
      if (this.func_233678_J__()) {
         if (!this.isChild() && !var1.hasModifier(field_234349_c_)) {
            var1.applyNonPersistentModifier(field_234349_c_);
         }

         this.func_241409_eY_();
      } else if (var1.hasModifier(field_234349_c_)) {
         var1.removeModifier(field_234349_c_);
      }

      this.func_241359_a_((Oм)this.world, true);
      if (this.getAttackTarget() != null) {
         this.func_241410_eZ_();
      }

      if (this.func_233678_J__()) {
         this.recentlyHit = this.ticksExisted;
      }

      super.updateAITasks();
   }

   public void func_230258_H__() {
      this.setAngerTime(field_234346_bv_.getRandomWithinRange(this.rand));
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return this.isInvulnerableTo(var1) ? false : super.attackEntityFrom(var1, var2);
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.GOLDEN_SWORD));
   }

   public int getAngerTime() {
      return this.field_234347_bw_;
   }

   @Override
   protected мЕ getSkullDrop() {
      return мЕ.EMPTY;
   }

   private void func_241409_eY_() {
      if (this.field_234345_bu_ > 0) {
         this.field_234345_bu_--;
         if (this.field_234345_bu_ == 0) {
            this.func_234353_eV_();
         }
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      this.writeAngerNBT(var1);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.readAngerNBT((Oм)this.world, var1);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_ZOMBIFIED_PIGLIN_DEATH;
   }

   private void func_241410_eZ_() {
      if (this.field_241401_bA_ > 0) {
         this.field_241401_bA_--;
      } else {
         if (this.getEntitySenses().canSee(this.getAttackTarget())) {
            this.func_241411_fa_();
         }

         this.field_241401_bA_ = field_241403_bz_.getRandomWithinRange(this.rand);
      }
   }

   @Override
   protected boolean shouldDrown() {
      return false;
   }

   public static void еС() {
      field_234344_b_ = UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718");
      field_234349_c_ = new ЭШ(field_234344_b_, "Attacking speed boost", 0.05, ЭШ$西.ADDITION);
      field_234350_d_ = БЧ.convertRange(0, 1);
      field_234346_bv_ = БЧ.convertRange(20, 39);
      field_241403_bz_ = БЧ.convertRange(4, 6);
   }

   @Override
   public void setAttackTarget(ск var1) {
      if (this.getAttackTarget() == null && var1 != null) {
         this.field_234345_bu_ = field_234350_d_.getRandomWithinRange(this.rand);
         this.field_241401_bA_ = field_241403_bz_.getRandomWithinRange(this.rand);
      }

      if (var1 instanceof М3) {
         this.func_230246_e_((М3)var1);
      }

      super.setAttackTarget(var1);
   }

   public static 西0$西 func_234352_eU_() {
      return ЭД.func_234342_eQ_()
         .createMutableAttribute(Эч.ZOMBIE_SPAWN_REINFORCEMENTS, 0.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.23F)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 5.0);
   }

   @Override
   protected void func_230291_eT_() {
      this.getAttribute(Эч.ZOMBIE_SPAWN_REINFORCEMENTS).setBaseValue(0.0);
   }

   @Override
   public boolean isNotColliding(да var1) {
      return var1.checkNoEntityCollision(this) && !var1.containsAnyLiquid(this.getBoundingBox());
   }

   private void func_241411_fa_() {
      double var1 = this.getAttributeValue(Эч.FOLLOW_RANGE);
      эл var3 = эл.fromVector(this.getPositionVec()).grow(var1, 10.0, var1);
      this.world
         .getLoadedEntitiesWithinAABB(Т2.class, var3)
         .stream()
         .filter(var1x -> var1x != this)
         .filter(var0 -> var0.getAttackTarget() == null)
         .filter(var1x -> !var1x.isOnSameTeam(this.getAttackTarget()))
         .forEach(var1x -> var1x.setAttackTarget(this.getAttackTarget()));
   }

   @Override
   public double getYOffset() {
      return this.isChild() ? -0.05 : -0.45;
   }

   public Т2(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.LAVA, 8.0F);
   }

   @Override
   public boolean func_230292_f_(М3 var1) {
      return this.func_233680_b_(var1);
   }

   public static boolean func_234351_b_(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var1.getDifficulty() != яl.PEACEFUL && var1.getBlockState(var3.down()).getBlock() != Рщ.NETHER_WART_BLOCK;
   }

   public void setAngerTime(int var1) {
      this.field_234347_bw_ = var1;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_ZOMBIFIED_PIGLIN_HURT;
   }

   @Override
   protected бВ getAmbientSound() {
      return this.func_233678_J__() ? фы.ENTITY_ZOMBIFIED_PIGLIN_ANGRY : фы.ENTITY_ZOMBIFIED_PIGLIN_AMBIENT;
   }

   private void func_234353_eV_() {
      this.playSound(фы.ENTITY_ZOMBIFIED_PIGLIN_ANGRY, this.getSoundVolume() * 2.0F, this.getSoundPitch() * 1.8F);
   }
}
