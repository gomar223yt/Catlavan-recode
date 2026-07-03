package sg;

import java.util.Random;

public class кш extends ЗO {
   boolean limitedLifespan;
   int limitedLifeTicks;
   чщ VEX_FLAGS;
   цМ boundOrigin;
   зЯ moveController = new ыш(this, this);
   Random rand;
   Ря goalSelector;
   Ря targetSelector;
   lЦ dataManager;
   0Ф owner;
   boolean noClip;
   int experienceValue = 3;

   public void setLimitedLife(int var1) {
      this.limitedLifespan = true;
      this.limitedLifeTicks = var1;
   }

   public static void _I/* $VF was: 4I*/() {
      VEX_FLAGS = lЦ.createKey(кш.class, КМ.BYTE);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("BoundX")) {
         this.boundOrigin = new цМ(var1.getInt("BoundX"), var1.getInt("BoundY"), var1.getInt("BoundZ"));
      }

      if (var1.contains("LifeTicks")) {
         this.setLimitedLife(var1.getInt("LifeTicks"));
      }
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(4, new юц(this));
      this.goalSelector.addGoal(8, new Р5(this));
      this.goalSelector.addGoal(9, new ЖЛ(this, М3.class, 3.0F, 1.0F));
      this.goalSelector.addGoal(10, new ЖЛ(this, 0Ф.class, 8.0F));
      this.targetSelector.addGoal(1, new Зщ(this, ьЧ.class).setCallsForHelp());
      this.targetSelector.addGoal(2, new АФ(this, this));
      this.targetSelector.addGoal(3, new 西Н(this, М3.class, true));
   }

   @Override
   public void move(弟А var1, Ды var2) {
      super.move(var1, var2);
      this.doBlockCollisions();
   }

   public цМ getBoundOrigin() {
      return this.boundOrigin;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(VEX_FLAGS, (byte)0);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.setEquipmentBasedOnDifficulty(var2);
      this.setEnchantmentBasedOnDifficulty(var2);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   public void setOwner(0Ф var1) {
      this.owner = var1;
   }

   private void setVexFlag(int var1, boolean var2) {
      int var3 = (Byte)this.dataManager.get(VEX_FLAGS);
      if (var2) {
         var3 |= var1;
      } else {
         var3 &= ~var1;
      }

      this.dataManager.set(VEX_FLAGS, (byte)(var3 & 0xFF));
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_VEX_HURT;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_VEX_AMBIENT;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.boundOrigin != null) {
         var1.putInt("BoundX", this.boundOrigin.getX());
         var1.putInt("BoundY", this.boundOrigin.getY());
         var1.putInt("BoundZ", this.boundOrigin.getZ());
      }

      if (this.limitedLifespan) {
         var1.putInt("LifeTicks", this.limitedLifeTicks);
      }
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_VEX_DEATH;
   }

   @Override
   public void tick() {
      this.noClip = true;
      super.tick();
      this.noClip = false;
      this.setNoGravity(true);
      if (this.limitedLifespan && --this.limitedLifeTicks <= 0) {
         this.limitedLifeTicks = 20;
         this.attackEntityFrom(ЪЭ.STARVE, 1.0F);
      }
   }

   @Override
   public float getBrightness() {
      return 1.0F;
   }

   private boolean getVexFlag(int var1) {
      byte var2 = (Byte)this.dataManager.get(VEX_FLAGS);
      return (var2 & var1) != 0;
   }

   public 0Ф getOwner() {
      return this.owner;
   }

   public кш(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.IRON_SWORD));
      this.setDropChance(м2.MAINHAND, 0.0F);
   }

   public static 西0$西 func_234321_m_() {
      return ЗO.func_234295_eP_().createMutableAttribute(Эч.MAX_HEALTH, 14.0).createMutableAttribute(Эч.ATTACK_DAMAGE, 4.0);
   }

   public void setCharging(boolean var1) {
      this.setVexFlag(1, var1);
   }

   public void setBoundOrigin(цМ var1) {
      this.boundOrigin = var1;
   }

   public boolean isCharging() {
      return this.getVexFlag(1);
   }
}
