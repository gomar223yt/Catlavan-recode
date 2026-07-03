package sg;

import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Random;
import java.util.function.Predicate;

public class З6 extends Е9 {
   boolean johnny;
   Вг world;
   Random rand;
   Predicate field_213681_b;
   Ря goalSelector;
   Ря targetSelector;

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_VINDICATOR_AMBIENT;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_VINDICATOR_DEATH;
   }

   @Override
   public бВ getRaidLossSound() {
      return фы.ENTITY_VINDICATOR_CELEBRATE;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.johnny) {
         var1.putBoolean("Johnny", true);
      }
   }

   public static 西0$西 func_234322_eI_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.35F)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 12.0)
         .createMutableAttribute(Эч.MAX_HEALTH, 24.0)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 5.0);
   }

   @Override
   protected void updateAITasks() {
      if (!this.isAIDisabled() && к衣.isGroundNavigator(this)) {
         boolean var1 = ((Oм)this.world).hasRaid(this.getPosition());
         ((хЮ)this.getNavigator()).setBreakDoors(var1);
      }

      super.updateAITasks();
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      бс var6 = super.onInitialSpawn(var1, var2, var3, var4, var5);
      ((хЮ)this.getNavigator()).setBreakDoors(true);
      this.setEquipmentBasedOnDifficulty(var2);
      this.setEnchantmentBasedOnDifficulty(var2);
      return var6;
   }

   @Override
   public void applyWaveBonus(int var1, boolean var2) {
      мЕ var3 = new мЕ(оТ.IRON_AXE);
      2Е var4 = this.getRaid();
      byte var5 = 1;
      if (var1 > var4.getWaves(яl.NORMAL)) {
         var5 = 2;
      }

      boolean var6 = this.rand.nextFloat() <= var4.getEnchantOdds();
      if (var6) {
         HashMap var7 = Maps.newHashMap();
         var7.put(Пъ.SHARPNESS, Integer.valueOf(var5));
         ЯО.setEnchantments(var7, var3);
      }

      this.setItemStackToSlot(м2.MAINHAND, var3);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_VINDICATOR_HURT;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("Johnny", 99)) {
         this.johnny = var1.getBoolean("Johnny");
      }
   }

   public З6(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public void setCustomName(щЖ var1) {
      super.setCustomName(var1);
      if (!this.johnny && var1 != null && var1.getString().equals("Johnny")) {
         this.johnny = true;
      }
   }

   @Override
   public Ч衣 getArmPose() {
      if (this.isAggressive()) {
         return Ч衣.ATTACKING;
      } else {
         return this.getCelebrating() ? Ч衣.CELEBRATING : Ч衣.CROSSED;
      }
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      if (this.getRaid() == null) {
         this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.IRON_AXE));
      }
   }

   @Override
   public boolean isOnSameTeam(ЪЮ var1) {
      if (super.isOnSameTeam(var1)) {
         return true;
      } else {
         return var1 instanceof ск && ((ск)var1).getCreatureAttribute() == lе.ILLAGER ? this.getTeam() == null && var1.getTeam() == null : false;
      }
   }

   public static void эф() {
      field_213681_b = var0 -> var0 == яl.NORMAL || var0 == яl.HARD;
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new йА(this));
      this.goalSelector.addGoal(2, new Иу(this, this));
      this.goalSelector.addGoal(3, new sg.ьЧ.ф(this, this, 10.0F));
      this.goalSelector.addGoal(4, new хю(this, this));
      this.targetSelector.addGoal(1, new Зщ(this, ьЧ.class).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
      this.targetSelector.addGoal(3, new 西Н(this, ЭЧ.class, true));
      this.targetSelector.addGoal(3, new 西Н(this, ПП.class, true));
      this.targetSelector.addGoal(4, new 3ю(this));
      this.goalSelector.addGoal(8, new ЮЬ(this, 0.6));
      this.goalSelector.addGoal(9, new ЖЛ(this, М3.class, 3.0F, 1.0F));
      this.goalSelector.addGoal(10, new ЖЛ(this, 0Ф.class, 8.0F));
   }
}
