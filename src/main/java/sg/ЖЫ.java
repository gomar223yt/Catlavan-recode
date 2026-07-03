package sg;

import java.util.Collection;
import java.util.Random;

public class ЖЫ extends ЗO {
   lЦ dataManager;
   чщ STATE;
   Ря goalSelector;
   Ря targetSelector;
   int timeSinceIgnited;
   int lastActiveTime;
   int fuseTime = 30;
   чщ POWERED;
   int explosionRadius = 3;
   чщ IGNITED;
   Вг world;
   Random rand;
   int droppedSkulls;
   boolean dead;

   public void setCreeperState(int var1) {
      this.dataManager.set(STATE, var1);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new эВ(this));
      this.goalSelector.addGoal(2, new х0(this));
      this.goalSelector.addGoal(3, new Ки(this, Пк.class, 6.0F, 1.0, 1.2));
      this.goalSelector.addGoal(3, new Ки(this, _Г.class, 6.0F, 1.0, 1.2));
      this.goalSelector.addGoal(4, new ЙЩ(this, 1.0, false));
      this.goalSelector.addGoal(5, new мэ(this, 0.8));
      this.goalSelector.addGoal(6, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(6, new 衣э(this));
      this.targetSelector.addGoal(1, new 西Н(this, М3.class, true));
      this.targetSelector.addGoal(2, new Зщ(this));
   }

   @Override
   public void tick() {
      if (this.isAlive()) {
         this.lastActiveTime = this.timeSinceIgnited;
         if (this.hasIgnited()) {
            this.setCreeperState(1);
         }

         int var1 = this.getCreeperState();
         if (var1 > 0 && this.timeSinceIgnited == 0) {
            this.playSound(фы.ENTITY_CREEPER_PRIMED, 1.0F, 0.5F);
         }

         this.timeSinceIgnited += var1;
         if (this.timeSinceIgnited < 0) {
            this.timeSinceIgnited = 0;
         }

         if (this.timeSinceIgnited >= this.fuseTime) {
            this.timeSinceIgnited = this.fuseTime;
            this.explode();
         }
      }

      super.tick();
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if ((Boolean)this.dataManager.get(POWERED)) {
         var1.putBoolean("powered", true);
      }

      var1.putShort("Fuse", (short)this.fuseTime);
      var1.putByte("ExplosionRadius", (byte)this.explosionRadius);
      var1.putBoolean("ignited", this.hasIgnited());
   }

   public boolean hasIgnited() {
      return (Boolean)this.dataManager.get(IGNITED);
   }

   @Override
   public int getMaxFallHeight() {
      return this.getAttackTarget() == null ? 3 : 3 + (int)(this.getHealth() - 1.0F);
   }

   private void spawnLingeringCloud() {
      Collection var1 = this.getActivePotionEffects();
      if (!var1.isEmpty()) {
         2Б var2 = new 2Б(this.world, this.getPosX(), this.getPosY(), this.getPosZ());
         var2.setRadius(2.5F);
         var2.setRadiusOnUse(-0.5F);
         var2.setWaitTime(10);
         var2.setDuration(var2.getDuration() / 2);
         var2.setRadiusPerTick(-var2.getRadius() / (float)var2.getDuration());

         for (хЛ var4 : var1) {
            var2.addEffect(new хЛ(var4));
         }

         this.world.addEntity(var2);
      }
   }

   public static void ю西() {
      STATE = lЦ.createKey(ЖЫ.class, КМ.VARINT);
      POWERED = lЦ.createKey(ЖЫ.class, КМ.BOOLEAN);
      IGNITED = lЦ.createKey(ЖЫ.class, КМ.BOOLEAN);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.dataManager.set(POWERED, var1.getBoolean("powered"));
      if (var1.contains("Fuse", 99)) {
         this.fuseTime = var1.getShort("Fuse");
      }

      if (var1.contains("ExplosionRadius", 99)) {
         this.explosionRadius = var1.getByte("ExplosionRadius");
      }

      if (var1.getBoolean("ignited")) {
         this.ignite();
      }
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_CREEPER_DEATH;
   }

   public ЖЫ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      return true;
   }

   @Override
   public void func_241841_a(Oм var1, АР var2) {
      super.func_241841_a(var1, var2);
      this.dataManager.set(POWERED, true);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(STATE, -1);
      this.dataManager.register(POWERED, false);
      this.dataManager.register(IGNITED, false);
   }

   public void ignite() {
      this.dataManager.set(IGNITED, true);
   }

   public boolean isCharged() {
      return (Boolean)this.dataManager.get(POWERED);
   }

   @Override
   protected _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (var3.getItem() == оТ.FLINT_AND_STEEL) {
         this.world
            .playSound(
               var1,
               this.getPosX(),
               this.getPosY(),
               this.getPosZ(),
               фы.ITEM_FLINTANDSTEEL_USE,
               this.getSoundCategory(),
               1.0F,
               this.rand.nextFloat() * 0.4F + 0.8F
            );
         if (!this.world.isRemote) {
            this.ignite();
            var3.damageItem(1, var1, var1x -> var1x.sendBreakAnimation(var2));
         }

         return _8.func_233537_a_(this.world.isRemote);
      } else {
         return super.func_230254_b_(var1, var2);
      }
   }

   public boolean ableToCauseSkullDrop() {
      return this.isCharged() && this.droppedSkulls < 1;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_CREEPER_HURT;
   }

   public static 西0$西 registerAttributes() {
      return ЗO.func_234295_eP_().createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25);
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      boolean var3 = super.onLivingFall(var1, var2);
      this.timeSinceIgnited = (int)((float)this.timeSinceIgnited + var1 * 1.5F);
      if (this.timeSinceIgnited > this.fuseTime - 5) {
         this.timeSinceIgnited = this.fuseTime - 5;
      }

      return var3;
   }

   private void explode() {
      if (!this.world.isRemote) {
         х var1 = this.world.getGameRules().getBoolean(вЯ.MOB_GRIEFING) ? х.DESTROY : х.NONE;
         float var2 = this.isCharged() ? 2.0F : 1.0F;
         this.dead = true;
         this.world.createExplosion(this, this.getPosX(), this.getPosY(), this.getPosZ(), (float)this.explosionRadius * var2, var1);
         this.remove();
         this.spawnLingeringCloud();
      }
   }

   @Override
   protected void dropSpecialItems(ЪЭ var1, int var2, boolean var3) {
      super.dropSpecialItems(var1, var2, var3);
      ЪЮ var4 = var1.getTrueSource();
      if (var4 != this && var4 instanceof ЖЫ) {
         ЖЫ var5 = (ЖЫ)var4;
         if (var5.ableToCauseSkullDrop()) {
            var5.incrementDroppedSkulls();
            this.entityDropItem(оТ.CREEPER_HEAD);
         }
      }
   }

   public void incrementDroppedSkulls() {
      this.droppedSkulls++;
   }

   public int getCreeperState() {
      return (Integer)this.dataManager.get(STATE);
   }

   public float getCreeperFlashIntensity(float var1) {
      return УХ.lerp(var1, (float)this.lastActiveTime, (float)this.timeSinceIgnited) / (float)(this.fuseTime - 2);
   }
}
