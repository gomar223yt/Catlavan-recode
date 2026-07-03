package sg;

import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class 0й extends Е9 {
   Random rand;
   Ря goalSelector;
   Ря targetSelector;
   ыO inventory = new ыO(5);
   lЦ dataManager;
   чщ DATA_CHARGING_STATE;
   int idleTime;

   private boolean func_213672_b(ф9 var1) {
      return this.isRaidActive() && var1 == оТ.WHITE_BANNER;
   }

   @Override
   public boolean isOnSameTeam(ЪЮ var1) {
      if (super.isOnSameTeam(var1)) {
         return true;
      } else {
         return var1 instanceof ск && ((ск)var1).getCreatureAttribute() == lе.ILLAGER ? this.getTeam() == null && var1.getTeam() == null : false;
      }
   }

   @Override
   protected void func_241844_w(float var1) {
      super.func_241844_w(var1);
      if (this.rand.nextInt(300) == 0) {
         мЕ var2 = this.getHeldItemMainhand();
         if (var2.getItem() == оТ.CROSSBOW) {
            Map var3 = ЯО.getEnchantments(var2);
            var3.putIfAbsent(Пъ.PIERCING, 1);
            ЯО.setEnchantments(var3, var2);
            this.setItemStackToSlot(м2.MAINHAND, var2);
         }
      }
   }

   @Override
   public int getMaxSpawnedInChunk() {
      return 1;
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(2, new sg.ьЧ.ф(this, this, 10.0F));
      this.goalSelector.addGoal(3, new 47(this, 1.0, 8.0F));
      this.goalSelector.addGoal(8, new ЮЬ(this, 0.6));
      this.goalSelector.addGoal(9, new ЖЛ(this, М3.class, 15.0F, 1.0F));
      this.goalSelector.addGoal(10, new ЖЛ(this, 0Ф.class, 15.0F));
      this.targetSelector.addGoal(1, new Зщ(this, ьЧ.class).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
      this.targetSelector.addGoal(3, new 西Н(this, ЭЧ.class, false));
      this.targetSelector.addGoal(3, new 西Н(this, ПП.class, true));
   }

   public _й/* $VF was: 0й*/(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_PILLAGER_HURT;
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.CROSSBOW));
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(DATA_CHARGING_STATE, false);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      Мк var2 = var1.getList("Inventory", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         мЕ var4 = мЕ.read(var2.getCompound(var3));
         if (!var4.isEmpty()) {
            this.inventory.addItem(var4);
         }
      }

      this.setCanPickUpLoot(true);
   }

   @Override
   public Ч衣 getArmPose() {
      if (this.isCharging()) {
         return Ч衣.CROSSBOW_CHARGE;
      } else if (this.canEquip(оТ.CROSSBOW)) {
         return Ч衣.CROSSBOW_HOLD;
      } else {
         return this.isAggressive() ? Ч衣.ATTACKING : Ч衣.NEUTRAL;
      }
   }

   @Override
   public boolean replaceItemInInventory(int var1, мЕ var2) {
      if (super.replaceItemInInventory(var1, var2)) {
         return true;
      } else {
         int var3 = var1 - 300;
         if (var3 >= 0 && var3 < this.inventory.getSizeInventory()) {
            this.inventory.setInventorySlotContents(var3, var2);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean isCharging() {
      return (Boolean)this.dataManager.get(DATA_CHARGING_STATE);
   }

   public void attackEntityWithRangedAttack(ск var1, float var2) {
      this.func_234281_b_(this, 1.6F);
   }

   @Override
   public float getBlockPathWeight(цМ var1, да var2) {
      йщ var3 = var2.getBlockState(var1.down());
      return !var3.isIn(Рщ.GRASS_BLOCK) && !var3.isIn(Рщ.SAND) ? 0.5F - var2.getBrightness(var1) : 10.0F;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_PILLAGER_DEATH;
   }

   public void setCharging(boolean var1) {
      this.dataManager.set(DATA_CHARGING_STATE, var1);
   }

   @Override
   protected void updateEquipmentIfNeeded(нр var1) {
      мЕ var2 = var1.getItem();
      if (var2.getItem() instanceof 弟Е) {
         super.updateEquipmentIfNeeded(var1);
      } else {
         ф9 var3 = var2.getItem();
         if (this.func_213672_b(var3)) {
            this.triggerItemPickupTrigger(var1);
            мЕ var4 = this.inventory.addItem(var2);
            if (var4.isEmpty()) {
               var1.remove();
            } else {
               var2.setCount(var4.getCount());
            }
         }
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.setEquipmentBasedOnDifficulty(var2);
      this.setEnchantmentBasedOnDifficulty(var2);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   public static void кс() {
      DATA_CHARGING_STATE = lЦ.createKey(0й.class, КМ.BOOLEAN);
   }

   @Override
   public void applyWaveBonus(int var1, boolean var2) {
      2Е var3 = this.getRaid();
      boolean var4 = this.rand.nextFloat() <= var3.getEnchantOdds();
      if (var4) {
         мЕ var5 = new мЕ(оТ.CROSSBOW);
         HashMap var6 = Maps.newHashMap();
         if (var1 > var3.getWaves(яl.NORMAL)) {
            var6.put(Пъ.QUICK_CHARGE, 2);
         } else if (var1 > var3.getWaves(яl.EASY)) {
            var6.put(Пъ.QUICK_CHARGE, 1);
         }

         var6.put(Пъ.MULTISHOT, 1);
         ЯО.setEnchantments(var6, var5);
         this.setItemStackToSlot(м2.MAINHAND, var5);
      }
   }

   @Override
   public boolean func_230280_a_(Ъф var1) {
      return var1 == оТ.CROSSBOW;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      Мк var2 = new Мк();

      for (int var3 = 0; var3 < this.inventory.getSizeInventory(); var3++) {
         мЕ var4 = this.inventory.getStackInSlot(var3);
         if (!var4.isEmpty()) {
            var2.add(var4.write(new ЛЛ()));
         }
      }

      var1.put("Inventory", var2);
   }

   public static 西0$西 func_234296_eI_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.35F)
         .createMutableAttribute(Эч.MAX_HEALTH, 24.0)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 5.0)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 32.0);
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_PILLAGER_AMBIENT;
   }

   @Override
   public бВ getRaidLossSound() {
      return фы.ENTITY_PILLAGER_CELEBRATE;
   }

   public void func_230284_a_(ск var1, мЕ var2, Щ7 var3, float var4) {
      this.func_234279_a_(this, var1, var3, var4, 1.6F);
   }

   public void func_230283_U__() {
      this.idleTime = 0;
   }
}
