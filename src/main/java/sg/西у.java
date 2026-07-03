package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;

public class 西у extends фй {
   ImmutableList field_242342_bo;
   ImmutableList field_242343_d;
   Вг world;
   int experienceValue = 20;

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_PIGLIN_BRUTE_AMBIENT;
   }

   @Override
   protected void func_241848_eP() {
      this.playSound(фы.ENTITY_PIGLIN_BRUTE_CONVRTED_TO_ZOMBIFIED, 1.0F, this.getSoundPitch());
   }

   protected void func_242345_eT() {
      this.playSound(фы.ENTITY_PIGLIN_BRUTE_ANGRY, 1.0F, this.getSoundPitch());
   }

   @Override
   protected ЭО$ф getBrainCodec() {
      return ЭО.createCodec(field_242342_bo, field_242343_d);
   }

   @Override
   public boolean func_230293_i_(мЕ var1) {
      return var1.getItem() == оТ.GOLDEN_AXE ? super.func_230293_i_(var1) : false;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_PIGLIN_BRUTE_DEATH;
   }

   public static 西0$西 func_242344_eS() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 50.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.35F)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 7.0);
   }

   public static void фБ() {
      field_242343_d = ImmutableList.of(西О.NEAREST_LIVING_ENTITIES, 西О.NEAREST_PLAYERS, 西О.NEAREST_ITEMS, 西О.HURT_BY, 西О.PIGLIN_BRUTE_SPECIFIC_SENSOR);
      field_242342_bo = ImmutableList.of(
         кы.LOOK_TARGET,
         кы.OPENED_DOORS,
         кы.MOBS,
         кы.VISIBLE_MOBS,
         кы.NEAREST_VISIBLE_PLAYER,
         кы.NEAREST_VISIBLE_TARGETABLE_PLAYER,
         кы.NEAREST_VISIBLE_ADULT_PIGLINS,
         кы.NEAREST_ADULT_PIGLINS,
         кы.HURT_BY,
         кы.HURT_BY_ENTITY,
         кы.WALK_TARGET,
         кы.CANT_REACH_WALK_TARGET_SINCE,
         new кы[]{кы.ATTACK_TARGET, кы.ATTACK_COOLING_DOWN, кы.INTERACTION_TARGET, кы.PATH, кы.ANGRY_AT, кы.NEAREST_VISIBLE_NEMESIS, кы.HOME}
      );
   }

   @Override
   public 0н func_234424_eM_() {
      return this.isAggressive() && this.func_242338_eO() ? 0н.ATTACKING_WITH_MELEE_WEAPON : 0н.DEFAULT;
   }

   @Override
   public boolean func_234422_eK_() {
      return false;
   }

   @Override
   protected void updateAITasks() {
      this.world.getProfiler().startSection("piglinBruteBrain");
      this.getBrain().tick((Oм)this.world, this);
      this.world.getProfiler().endSection();
      5I.func_242358_b(this);
      5I.func_242360_c(this);
      super.updateAITasks();
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      boolean var3 = super.attackEntityFrom(var1, var2);
      if (this.world.isRemote) {
         return false;
      } else {
         if (var3 && var1.getTrueSource() instanceof ск) {
            5I.func_242353_a(this, (ск)var1.getTrueSource());
         }

         return var3;
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      5I.func_242352_a(this);
      this.setEquipmentBasedOnDifficulty(var2);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   @Override
   public ЭО getBrain() {
      return super.getBrain();
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_PIGLIN_BRUTE_STEP, 0.15F, 1.0F);
   }

   public 西у(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.GOLDEN_AXE));
   }

   @Override
   protected ЭО createBrain(Dynamic var1) {
      return 5I.func_242354_a(this, this.getBrainCodec().deserialize(var1));
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_PIGLIN_BRUTE_HURT;
   }
}
