package sg;

import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;

public class Ы6 extends ЗO {
   int ticksExisted;
   int field_226536_bz_ = Integer.MIN_VALUE;
   Вг world;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   Random rand;
   boolean isJumping;
   int targetChangeTime;
   lЦ dataManager;
   чщ SCREAMING;
   чщ field_226535_bx_;
   ЭШ ATTACKING_SPEED_BOOST;
   чщ CARRIED_BLOCK;
   Ъ1 field_234286_bz_;
   UUID field_234285_bB_;
   UUID ATTACKING_SPEED_BOOST_ID;
   Predicate field_213627_bA;
   int field_234284_bA_;
   float stepHeight = 1.0F;
   Ря goalSelector;
   Ря targetSelector;

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_ENDERMAN_DEATH;
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 2.55F;
   }

   public void func_226539_l_() {
      if (this.ticksExisted >= this.field_226536_bz_ + 400) {
         this.field_226536_bz_ = this.ticksExisted;
         if (!this.isSilent()) {
            this.world.playSound(this.getPosX(), this.getPosYEye(), this.getPosZ(), фы.ENTITY_ENDERMAN_STARE, this.getSoundCategory(), 2.5F, 1.0F, false);
         }
      }
   }

   private boolean teleportTo(double var1, double var3, double var5) {
      цМ$Л var7 = new цМ$Л(var1, var3, var5);

      while (var7.getY() > 0 && !this.world.getBlockState(var7).getMaterial().blocksMovement()) {
         var7.move(弟l.DOWN);
      }

      йщ var8 = this.world.getBlockState(var7);
      boolean var9 = var8.getMaterial().blocksMovement();
      boolean var10 = var8.getFluidState().isTagged(оI.WATER);
      if (var9 && !var10) {
         boolean var11 = this.attemptTeleport(var1, var3, var5, true);
         if (var11 && !this.isSilent()) {
            this.world.playSound((М3)null, this.prevPosX, this.prevPosY, this.prevPosZ, фы.ENTITY_ENDERMAN_TELEPORT, this.getSoundCategory(), 1.0F, 1.0F);
            this.playSound(фы.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
         }

         return var11;
      } else {
         return false;
      }
   }

   @Override
   public void livingTick() {
      if (this.world.isRemote) {
         for (int var1 = 0; var1 < 2; var1++) {
            this.world
               .addParticle(
                  ъН.PORTAL,
                  this.getPosXRandom(0.5),
                  this.getPosYRandom() - 0.25,
                  this.getPosZRandom(0.5),
                  (this.rand.nextDouble() - 0.5) * 2.0,
                  -this.rand.nextDouble(),
                  (this.rand.nextDouble() - 0.5) * 2.0
               );
         }
      }

      this.isJumping = false;
      if (!this.world.isRemote) {
         this.func_241359_a_((Oм)this.world, true);
      }

      super.livingTick();
   }

   @Override
   public void setAttackTarget(ск var1) {
      super.setAttackTarget(var1);
      лр var2 = this.getAttribute(Эч.MOVEMENT_SPEED);
      if (var1 == null) {
         this.targetChangeTime = 0;
         this.dataManager.set(SCREAMING, false);
         this.dataManager.set(field_226535_bx_, false);
         var2.removeModifier(ATTACKING_SPEED_BOOST);
      } else {
         this.targetChangeTime = this.ticksExisted;
         this.dataManager.set(SCREAMING, true);
         if (!var2.hasModifier(ATTACKING_SPEED_BOOST)) {
            var2.applyNonPersistentModifier(ATTACKING_SPEED_BOOST);
         }
      }
   }

   public void setHeldBlockState(йщ var1) {
      this.dataManager.set(CARRIED_BLOCK, Optional.ofNullable(var1));
   }

   public void func_230258_H__() {
      this.setAngerTime(field_234286_bz_.getRandomWithinRange(this.rand));
   }

   public void func_226538_eu_() {
      this.dataManager.set(field_226535_bx_, true);
   }

   public boolean func_226537_et_() {
      return (Boolean)this.dataManager.get(field_226535_bx_);
   }

   public boolean isScreaming() {
      return (Boolean)this.dataManager.get(SCREAMING);
   }

   @Override
   public boolean isWaterSensitive() {
      return true;
   }

   @Override
   protected void updateAITasks() {
      if (this.world.isDaytime() && this.ticksExisted >= this.targetChangeTime + 600) {
         float var1 = this.getBrightness();
         if (var1 > 0.5F && this.world.canSeeSky(this.getPosition()) && this.rand.nextFloat() * 30.0F < (var1 - 0.4F) * 2.0F) {
            this.setAttackTarget((ск)null);
            this.teleportRandomly();
         }
      }

      super.updateAITasks();
   }

   public void setAngerTarget(UUID var1) {
      this.field_234285_bB_ = var1;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      йщ var2 = null;
      if (var1.contains("carriedBlockState", 10)) {
         var2 = ЦР.readBlockState(var1.getCompound("carriedBlockState"));
         if (var2.isAir()) {
            var2 = null;
         }
      }

      this.setHeldBlockState(var2);
      this.readAngerNBT((Oм)this.world, var1);
   }

   public static void чщ() {
      ATTACKING_SPEED_BOOST_ID = UUID.fromString("020E0DFB-87AE-4653-9556-831010E291A0");
      ATTACKING_SPEED_BOOST = new ЭШ(ATTACKING_SPEED_BOOST_ID, "Attacking speed boost", 0.15F, ЭШ$西.ADDITION);
      CARRIED_BLOCK = lЦ.createKey(Ы6.class, КМ.OPTIONAL_BLOCK_STATE);
      SCREAMING = lЦ.createKey(Ы6.class, КМ.BOOLEAN);
      field_226535_bx_ = lЦ.createKey(Ы6.class, КМ.BOOLEAN);
      field_213627_bA = var0 -> var0 instanceof ыА && ((ыА)var0).isSpawnedByPlayer();
      field_234286_bz_ = БЧ.convertRange(20, 39);
   }

   public йщ getHeldBlockState() {
      return (йщ)((Optional)this.dataManager.get(CARRIED_BLOCK)).orElse((йщ)null);
   }

   public void setAngerTime(int var1) {
      this.field_234284_bA_ = var1;
   }

   @Override
   public boolean preventDespawn() {
      return super.preventDespawn() || this.getHeldBlockState() != null;
   }

   private boolean teleportToEntity(ЪЮ var1) {
      Ды var2 = new Ды(this.getPosX() - var1.getPosX(), this.getPosYHeight(0.5) - var1.getPosYEye(), this.getPosZ() - var1.getPosZ());
      var2 = var2.normalize();
      double var3 = 16.0;
      double var5 = this.getPosX() + (this.rand.nextDouble() - 0.5) * 8.0 - var2.x * 16.0;
      double var7 = this.getPosY() + (double)(this.rand.nextInt(16) - 8) - var2.y * 16.0;
      double var9 = this.getPosZ() + (this.rand.nextDouble() - 0.5) * 8.0 - var2.z * 16.0;
      return this.teleportTo(var5, var7, var9);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(CARRIED_BLOCK, Optional.empty());
      this.dataManager.register(SCREAMING, false);
      this.dataManager.register(field_226535_bx_, false);
   }

   public UUID getAngerTarget() {
      return this.field_234285_bB_;
   }

   public int getAngerTime() {
      return this.field_234284_bA_;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else if (var1 instanceof Ц5) {
         for (int var4 = 0; var4 < 64; var4++) {
            if (this.teleportRandomly()) {
               return true;
            }
         }

         return false;
      } else {
         boolean var3 = super.attackEntityFrom(var1, var2);
         if (!this.world.isRemote() && !(var1.getTrueSource() instanceof ск) && this.rand.nextInt(10) != 0) {
            this.teleportRandomly();
         }

         return var3;
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return this.isScreaming() ? фы.ENTITY_ENDERMAN_SCREAM : фы.ENTITY_ENDERMAN_AMBIENT;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      йщ var2 = this.getHeldBlockState();
      if (var2 != null) {
         var1.put("carriedBlockState", ЦР.writeBlockState(var2));
      }

      this.writeAngerNBT(var1);
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (SCREAMING.equals(var1) && this.func_226537_et_() && this.world.isRemote) {
         this.func_226539_l_();
      }

      super.notifyDataManagerChange(var1);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_ENDERMAN_HURT;
   }

   protected boolean teleportRandomly() {
      if (!this.world.isRemote() && this.isAlive()) {
         double var1 = this.getPosX() + (this.rand.nextDouble() - 0.5) * 64.0;
         double var3 = this.getPosY() + (double)(this.rand.nextInt(64) - 32);
         double var5 = this.getPosZ() + (this.rand.nextDouble() - 0.5) * 64.0;
         return this.teleportTo(var1, var3, var5);
      } else {
         return false;
      }
   }

   public Ы6(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.WATER, -1.0F);
   }

   private boolean shouldAttackPlayer(М3 var1) {
      мЕ var2 = (мЕ)var1.inventory.armorInventory.get(3);
      if (var2.getItem() == Рщ.CARVED_PUMPKIN.asItem()) {
         return false;
      } else {
         Ды var3 = var1.getLook(1.0F).normalize();
         Ды var4 = new Ды(this.getPosX() - var1.getPosX(), this.getPosYEye() - var1.getPosYEye(), this.getPosZ() - var1.getPosZ());
         double var5 = var4.length();
         var4 = var4.normalize();
         double var7 = var3.dotProduct(var4);
         return var7 > 1.0 - 0.025 / var5 ? var1.canEntityBeSeen(this) : false;
      }
   }

   @Override
   protected void dropSpecialItems(ЪЭ var1, int var2, boolean var3) {
      super.dropSpecialItems(var1, var2, var3);
      йщ var4 = this.getHeldBlockState();
      if (var4 != null) {
         this.entityDropItem(var4.getBlock());
      }
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new Ои(this));
      this.goalSelector.addGoal(2, new ЙЩ(this, 1.0, false));
      this.goalSelector.addGoal(7, new мэ(this, 1.0, 0.0F));
      this.goalSelector.addGoal(8, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(8, new 衣э(this));
      this.goalSelector.addGoal(10, new цц(this));
      this.goalSelector.addGoal(11, new Ж2(this));
      this.targetSelector.addGoal(1, new 5Ю(this, this::func_233680_b_));
      this.targetSelector.addGoal(2, new Зщ(this));
      this.targetSelector.addGoal(3, new 西Н(this, ыА.class, 10, true, false, field_213627_bA));
      this.targetSelector.addGoal(4, new Аш(this, false));
   }

   public static 西0$西 func_234287_m_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 40.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3F)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 7.0)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 64.0);
   }
}
