package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.List;
import java.util.Optional;

public class жЯ extends ЗO {
   int field_234325_bu_;
   int experienceValue = 5;
   ImmutableList field_234326_c_;
   ImmutableList field_234324_b_;
   Вг world;
   ЭО brain;
   чщ field_234327_d_;
   lЦ dataManager;

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_ZOGLIN_STEP, 0.15F, 1.0F);
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 4) {
         this.field_234325_bu_ = 10;
         this.playSound(фы.ENTITY_ZOGLIN_ATTACK, 1.0F, this.getSoundPitch());
      } else {
         super.handleStatusUpdate(var1);
      }
   }

   private static void func_234330_c_(ЭО var0) {
      var0.registerActivity(
         必б.FIGHT, 10, ImmutableList.of(new 8С(1.0F), new юз(жЯ::func_234331_eI_, new у_(40)), new юз(жЯ::isChild, new у_(15)), new сГ()), кы.ATTACK_TARGET
      );
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_ZOGLIN_HURT;
   }

   public жЯ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected ЭО$ф getBrainCodec() {
      return ЭО.createCodec(field_234326_c_, field_234324_b_);
   }

   @Override
   protected void constructKnockBackVector(ск var1) {
      if (!this.isChild()) {
         чВ.func_234404_b_(this, var1);
      }
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      if (!(var1 instanceof ск)) {
         return false;
      } else {
         this.field_234325_bu_ = 10;
         this.world.setEntityState(this, (byte)4);
         this.playSound(фы.ENTITY_ZOGLIN_ATTACK, 1.0F, this.getSoundPitch());
         return чВ.func_234403_a_(this, (ск)var1);
      }
   }

   protected void func_234332_eJ_() {
      必б var1 = (必б)this.brain.getTemporaryActivity().orElse((必б)null);
      this.brain.switchActivities(ImmutableList.of(必б.FIGHT, 必б.IDLE));
      必б var2 = (必б)this.brain.getTemporaryActivity().orElse((必б)null);
      if (var2 == 必б.FIGHT && var1 != 必б.FIGHT) {
         this.func_234334_eN_();
      }

      this.setAggroed(this.brain.hasMemory(кы.ATTACK_TARGET));
   }

   public int func_230290_eL_() {
      return this.field_234325_bu_;
   }

   @Override
   public double getMountedYOffset() {
      return (double)this.getHeight() - (this.isChild() ? 0.2 : 0.15);
   }

   public static void МЛ() {
      field_234327_d_ = lЦ.createKey(жЯ.class, КМ.BOOLEAN);
      field_234324_b_ = ImmutableList.of(西О.NEAREST_LIVING_ENTITIES, 西О.NEAREST_PLAYERS);
      field_234326_c_ = ImmutableList.of(
         кы.MOBS,
         кы.VISIBLE_MOBS,
         кы.NEAREST_VISIBLE_PLAYER,
         кы.NEAREST_VISIBLE_TARGETABLE_PLAYER,
         кы.LOOK_TARGET,
         кы.WALK_TARGET,
         кы.CANT_REACH_WALK_TARGET_SINCE,
         кы.PATH,
         кы.ATTACK_TARGET,
         кы.ATTACK_COOLING_DOWN
      );
   }

   @Override
   public boolean isChild() {
      return (Boolean)this.getDataManager().get(field_234327_d_);
   }

   @Override
   public ЭО getBrain() {
      return super.getBrain();
   }

   private Optional func_234335_eQ_() {
      return ((List)this.getBrain().getMemory(кы.VISIBLE_MOBS).orElse(ImmutableList.of())).stream().filter(жЯ::func_234337_j_).findFirst();
   }

   private void func_234338_k_(ск var1) {
      this.brain.removeMemory(кы.CANT_REACH_WALK_TARGET_SINCE);
      this.brain.replaceMemory(кы.ATTACK_TARGET, var1, 200L);
   }

   private static void func_234329_b_(ЭО var0) {
      var0.registerActivity(
         必б.IDLE,
         10,
         ImmutableList.of(
            new ыШ(жЯ::func_234335_eQ_),
            new м衣(new ек(8.0F), Ъ1.createRangedInteger(30, 60)),
            new ЫЩ(ImmutableList.of(Pair.of(new Уг(0.4F), 2), Pair.of(new йС(0.4F, 3), 2), Pair.of(new Ы弟(30, 60), 1)))
         )
      );
   }

   @Override
   protected ЭО createBrain(Dynamic var1) {
      ЭО var2 = this.getBrainCodec().deserialize(var1);
      func_234328_a_(var2);
      func_234329_b_(var2);
      func_234330_c_(var2);
      var2.setDefaultActivities(ImmutableSet.of(必б.CORE));
      var2.setFallbackActivity(必б.IDLE);
      var2.switchToFallbackActivity();
      return var2;
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.UNDEAD;
   }

   @Override
   protected void sendDebugPackets() {
      super.sendDebugPackets();
      Э9.sendLivingEntity(this);
   }

   @Override
   protected бВ getAmbientSound() {
      if (this.world.isRemote) {
         return null;
      } else {
         return this.brain.hasMemory(кы.ATTACK_TARGET) ? фы.ENTITY_ZOGLIN_ANGRY : фы.ENTITY_ZOGLIN_AMBIENT;
      }
   }

   @Override
   protected void updateAITasks() {
      this.world.getProfiler().startSection("zoglinBrain");
      this.getBrain().tick((Oм)this.world, this);
      this.world.getProfiler().endSection();
      this.func_234332_eJ_();
   }

   @Override
   public void livingTick() {
      if (this.field_234325_bu_ > 0) {
         this.field_234325_bu_--;
      }

      super.livingTick();
   }

   @Override
   public void setChild(boolean var1) {
      this.getDataManager().set(field_234327_d_, var1);
      if (!this.world.isRemote && var1) {
         this.getAttribute(Эч.ATTACK_DAMAGE).setBaseValue(0.5);
      }
   }

   private static boolean func_234337_j_(ск var0) {
      1Х var1 = var0.getType();
      return var1 != 1Х.ZOGLIN && var1 != 1Х.CREEPER && 诶А.CAN_HOSTILE_AI_TARGET.test(var0);
   }

   private static void func_234328_a_(ЭО var0) {
      var0.registerActivity(必б.CORE, 0, ImmutableList.of(new ПЧ(45, 90), new _я()));
   }

   @Override
   public boolean canBeLeashedTo(М3 var1) {
      return !this.getLeashed();
   }

   public boolean func_234331_eI_() {
      return !this.isChild();
   }

   protected void func_234334_eN_() {
      this.playSound(фы.ENTITY_ZOGLIN_ANGRY, 1.0F, this.getSoundPitch());
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      boolean var3 = super.attackEntityFrom(var1, var2);
      if (this.world.isRemote) {
         return false;
      } else if (var3 && var1.getTrueSource() instanceof ск) {
         ск var4 = (ск)var1.getTrueSource();
         if (诶А.CAN_HOSTILE_AI_TARGET.test(var4) && !Ьи.isTargetWithinDistance(this, var4, 4.0)) {
            this.func_234338_k_(var4);
         }

         return var3;
      } else {
         return var3;
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.isChild()) {
         var1.putBoolean("IsBaby", true);
      }
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      super.notifyDataManagerChange(var1);
      if (field_234327_d_.equals(var1)) {
         this.recalculateSize();
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.getBoolean("IsBaby")) {
         this.setChild(true);
      }
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_ZOGLIN_DEATH;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(field_234327_d_, false);
   }

   public static 西0$西 func_234339_m_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 40.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3F)
         .createMutableAttribute(Эч.KNOCKBACK_RESISTANCE, 0.6F)
         .createMutableAttribute(Эч.ATTACK_KNOCKBACK, 1.0)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 6.0);
   }
}
