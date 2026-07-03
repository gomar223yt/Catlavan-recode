package sg;

import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.util.Random;

public abstract class ЭЪ extends ЗO {
   Вг world;
   Ря goalSelector;
   ЙЩ aiAttackOnCollide;
   ГТ aiArrowAttack = new ГТ(this, 1.0, 20, 15.0F);
   Ря targetSelector;
   float renderYawOffset;
   Random rand;
   float[] inventoryArmorDropChances;

   protected жг fireArrow(мЕ var1, float var2) {
      return Хя.fireArrow(this, var1, var2);
   }

   public void setCombatTask() {
      if (this.world != null && !this.world.isRemote) {
         this.goalSelector.removeGoal(this.aiAttackOnCollide);
         this.goalSelector.removeGoal(this.aiArrowAttack);
         мЕ var1 = this.getHeldItem(Хя.getHandWith(this, оТ.BOW));
         if (var1.getItem() == оТ.BOW) {
            byte var2 = 20;
            if (this.world.getDifficulty() != яl.HARD) {
               var2 = 40;
            }

            this.aiArrowAttack.setAttackCooldown(var2);
            this.goalSelector.addGoal(4, this.aiArrowAttack);
         } else {
            this.goalSelector.addGoal(4, this.aiAttackOnCollide);
         }
      }
   }

   protected ЭЪ(1Х var1, Вг var2) {
      super(var1, var2);
      this.aiAttackOnCollide = new ЮВ(this, this, 1.2, false);
      this.setCombatTask();
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(this.getStepSound(), 0.15F, 1.0F);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(2, new 6Л(this));
      this.goalSelector.addGoal(3, new 7ъ(this, 1.0));
      this.goalSelector.addGoal(3, new Ки(this, Уж.class, 6.0F, 1.0, 1.2));
      this.goalSelector.addGoal(5, new мэ(this, 1.0));
      this.goalSelector.addGoal(6, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(6, new 衣э(this));
      this.targetSelector.addGoal(1, new Зщ(this));
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
      this.targetSelector.addGoal(3, new 西Н(this, ПП.class, true));
      this.targetSelector.addGoal(3, new 西Н(this, ФИ.class, 10, true, false, ФИ.TARGET_DRY_BABY));
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setCombatTask();
   }

   @Override
   public void updateRidden() {
      super.updateRidden();
      if (this.getRidingEntity() instanceof Гл) {
         Гл var1 = (Гл)this.getRidingEntity();
         this.renderYawOffset = var1.renderYawOffset;
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      var4 = super.onInitialSpawn(var1, var2, var3, var4, var5);
      this.setEquipmentBasedOnDifficulty(var2);
      this.setEnchantmentBasedOnDifficulty(var2);
      this.setCombatTask();
      this.setCanPickUpLoot(this.rand.nextFloat() < 0.55F * var2.getClampedAdditionalDifficulty());
      if (this.getItemStackFromSlot(м2.HEAD).isEmpty()) {
         LocalDate var6 = LocalDate.now();
         int var7 = var6.get(ChronoField.DAY_OF_MONTH);
         int var8 = var6.get(ChronoField.MONTH_OF_YEAR);
         if (var8 == 10 && var7 == 31 && this.rand.nextFloat() < 0.25F) {
            this.setItemStackToSlot(м2.HEAD, new мЕ(this.rand.nextFloat() < 0.1F ? Рщ.JACK_O_LANTERN : Рщ.CARVED_PUMPKIN));
            this.inventoryArmorDropChances[м2.HEAD.getIndex()] = 0.0F;
         }
      }

      return var4;
   }

   @Override
   public double getYOffset() {
      return -0.6;
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 1.74F;
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      super.setEquipmentBasedOnDifficulty(var1);
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.BOW));
   }

   abstract бВ getStepSound();

   @Override
   public void livingTick() {
      boolean var1 = this.isInDaylight();
      if (var1) {
         мЕ var2 = this.getItemStackFromSlot(м2.HEAD);
         if (!var2.isEmpty()) {
            if (var2.isDamageable()) {
               var2.setDamage(var2.getDamage() + this.rand.nextInt(2));
               if (var2.getDamage() >= var2.getMaxDamage()) {
                  this.sendBreakAnimation(м2.HEAD);
                  this.setItemStackToSlot(м2.HEAD, мЕ.EMPTY);
               }
            }

            var1 = false;
         }

         if (var1) {
            this.setFire(8);
         }
      }

      super.livingTick();
   }

   public static 西0$西 registerAttributes() {
      return ЗO.func_234295_eP_().createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25);
   }

   @Override
   public void setItemStackToSlot(м2 var1, мЕ var2) {
      super.setItemStackToSlot(var1, var2);
      if (!this.world.isRemote) {
         this.setCombatTask();
      }
   }

   public void attackEntityWithRangedAttack(ск var1, float var2) {
      мЕ var3 = this.findAmmo(this.getHeldItem(Хя.getHandWith(this, оТ.BOW)));
      жг var4 = this.fireArrow(var3, var2);
      double var5 = var1.getPosX() - this.getPosX();
      double var7 = var1.getPosYHeight(0.3333333333333333) - var4.getPosY();
      double var9 = var1.getPosZ() - this.getPosZ();
      double var11 = (double)УХ.sqrt(var5 * var5 + var9 * var9);
      var4.shoot(var5, var7 + var11 * 0.2F, var9, 1.6F, (float)(14 - this.world.getDifficulty().getId() * 4));
      this.playSound(фы.ENTITY_SKELETON_SHOOT, 1.0F, 1.0F / (this.getRNG().nextFloat() * 0.4F + 0.8F));
      this.world.addEntity(var4);
   }

   @Override
   public boolean func_230280_a_(Ъф var1) {
      return var1 == оТ.BOW;
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.UNDEAD;
   }
}
