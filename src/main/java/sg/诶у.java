package sg;

import java.util.Random;
import java.util.function.Predicate;

public class 诶у extends ьЧ {
   Вг world;
   Predicate field_213690_b;
   Random rand;
   int attackTick;
   float renderYawOffset;
   int roarTick;
   int stunTick;
   float stepHeight = 1.0F;
   int experienceValue = 20;
   boolean collidedHorizontally;
   boolean onGround;
   Ря goalSelector;
   Ря targetSelector;

   private void roar() {
      if (this.isAlive()) {
         for (ЪЮ var2 : this.world.getEntitiesWithinAABB(ск.class, this.getBoundingBox().grow(4.0), field_213690_b)) {
            if (!(var2 instanceof Е9)) {
               var2.attackEntityFrom(ЪЭ.causeMobDamage(this), 6.0F);
            }

            this.launch(var2);
         }

         Ды var9 = this.getBoundingBox().getCenter();

         for (int var10 = 0; var10 < 40; var10++) {
            double var3 = this.rand.nextGaussian() * 0.2;
            double var5 = this.rand.nextGaussian() * 0.2;
            double var7 = this.rand.nextGaussian() * 0.2;
            this.world.addParticle(ъН.POOF, var9.x, var9.y, var9.z, var3, var5, var7);
         }
      }
   }

   public int func_213683_l() {
      return this.attackTick;
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      this.attackTick = 10;
      this.world.setEntityState(this, (byte)4);
      this.playSound(фы.ENTITY_RAVAGER_ATTACK, 1.0F, 1.0F);
      return super.attackEntityAsMob(var1);
   }

   @Override
   public void applyWaveBonus(int var1, boolean var2) {
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_RAVAGER_STEP, 0.15F, 1.0F);
   }

   private void launch(ЪЮ var1) {
      double var2 = var1.getPosX() - this.getPosX();
      double var4 = var1.getPosZ() - this.getPosZ();
      double var6 = Math.max(var2 * var2 + var4 * var4, 0.001);
      var1.addVelocity(var2 / var6 * 4.0, 0.2, var4 / var6 * 4.0);
   }

   private void func_213682_eh() {
      if (this.rand.nextInt(6) == 0) {
         double var1 = this.getPosX()
            - (double)this.getWidth() * Math.sin((double)(this.renderYawOffset * (float) (Math.PI / 180.0)))
            + (this.rand.nextDouble() * 0.6 - 0.3);
         double var3 = this.getPosY() + (double)this.getHeight() - 0.3;
         double var5 = this.getPosZ()
            + (double)this.getWidth() * Math.cos((double)(this.renderYawOffset * (float) (Math.PI / 180.0)))
            + (this.rand.nextDouble() * 0.6 - 0.3);
         this.world.addParticle(ъН.ENTITY_EFFECT, var1, var3, var5, 0.4980392156862745, 0.5137254901960784, 0.5725490196078431);
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_RAVAGER_AMBIENT;
   }

   public int func_213687_eg() {
      return this.roarTick;
   }

   @Override
   protected 诶М createNavigator(Вг var1) {
      return new ц(this, var1);
   }

   @Override
   public int getHorizontalFaceSpeed() {
      return 45;
   }

   @Override
   public boolean canEntityBeSeen(ЪЮ var1) {
      return this.stunTick <= 0 && this.roarTick <= 0 ? super.canEntityBeSeen(var1) : false;
   }

   @Override
   protected void constructKnockBackVector(ск var1) {
      if (this.roarTick == 0) {
         if (this.rand.nextDouble() < 0.5) {
            this.stunTick = 40;
            this.playSound(фы.ENTITY_RAVAGER_STUNNED, 1.0F, 1.0F);
            this.world.setEntityState(this, (byte)39);
            var1.applyEntityCollision(this);
         } else {
            this.launch(var1);
         }

         var1.velocityChanged = true;
      }
   }

   public static void _7к/* $VF was: 07к*/() {
      field_213690_b = var0 -> var0.isAlive() && !(var0 instanceof 诶у);
   }

   public 诶у(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public ЪЮ getControllingPassenger() {
      return this.getPassengers().isEmpty() ? null : (ЪЮ)this.getPassengers().get(0);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.attackTick = var1.getInt("AttackTick");
      this.stunTick = var1.getInt("StunTick");
      this.roarTick = var1.getInt("RoarTick");
   }

   @Override
   protected boolean isMovementBlocked() {
      return super.isMovementBlocked() || this.attackTick > 0 || this.stunTick > 0 || this.roarTick > 0;
   }

   @Override
   public boolean canBeLeader() {
      return false;
   }

   @Override
   public boolean isNotColliding(да var1) {
      return !var1.containsAnyLiquid(this.getBoundingBox());
   }

   @Override
   public бВ getRaidLossSound() {
      return фы.ENTITY_RAVAGER_CELEBRATE;
   }

   public int func_213684_dX() {
      return this.stunTick;
   }

   @Override
   public double getMountedYOffset() {
      return 2.1;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_RAVAGER_DEATH;
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.isAlive()) {
         if (this.isMovementBlocked()) {
            this.getAttribute(Эч.MOVEMENT_SPEED).setBaseValue(0.0);
         } else {
            double var1 = this.getAttackTarget() != null ? 0.35 : 0.3;
            double var3 = this.getAttribute(Эч.MOVEMENT_SPEED).getBaseValue();
            this.getAttribute(Эч.MOVEMENT_SPEED).setBaseValue(УХ.lerp(0.1, var3, var1));
         }

         if (this.collidedHorizontally && this.world.getGameRules().getBoolean(вЯ.MOB_GRIEFING)) {
            boolean var7 = false;
            эл var2 = this.getBoundingBox().grow(0.2);

            for (цМ var4 : цМ.getAllInBoxMutable(
               УХ.floor(var2.minX), УХ.floor(var2.minY), УХ.floor(var2.minZ), УХ.floor(var2.maxX), УХ.floor(var2.maxY), УХ.floor(var2.maxZ)
            )) {
               йщ var5 = this.world.getBlockState(var4);
               Лм var6 = var5.getBlock();
               if (var6 instanceof ац) {
                  var7 = this.world.destroyBlock(var4, true, this) || var7;
               }
            }

            if (!var7 && this.onGround) {
               this.jump();
            }
         }

         if (this.roarTick > 0) {
            this.roarTick--;
            if (this.roarTick == 10) {
               this.roar();
            }
         }

         if (this.attackTick > 0) {
            this.attackTick--;
         }

         if (this.stunTick > 0) {
            this.stunTick--;
            this.func_213682_eh();
            if (this.stunTick == 0) {
               this.playSound(фы.ENTITY_RAVAGER_ROAR, 1.0F, 1.0F);
               this.roarTick = 20;
            }
         }
      }
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(4, new Ни(this));
      this.goalSelector.addGoal(5, new мэ(this, 0.4));
      this.goalSelector.addGoal(6, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(10, new ЖЛ(this, 0Ф.class, 8.0F));
      this.targetSelector.addGoal(2, new Зщ(this, ьЧ.class).setCallsForHelp());
      this.targetSelector.addGoal(3, new 西Н(this, М3.class, true));
      this.targetSelector.addGoal(4, new 西Н(this, ЭЧ.class, true));
      this.targetSelector.addGoal(4, new 西Н(this, ПП.class, true));
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_RAVAGER_HURT;
   }

   @Override
   public boolean canBeSteered() {
      return !this.isAIDisabled() && this.getControllingPassenger() instanceof ск;
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 4) {
         this.attackTick = 10;
         this.playSound(фы.ENTITY_RAVAGER_ATTACK, 1.0F, 1.0F);
      } else if (var1 == 39) {
         this.stunTick = 40;
      }

      super.handleStatusUpdate(var1);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("AttackTick", this.attackTick);
      var1.putInt("StunTick", this.stunTick);
      var1.putInt("RoarTick", this.roarTick);
   }

   @Override
   protected void updateMovementGoalFlags() {
      boolean var1 = !(this.getControllingPassenger() instanceof 0Ф) || this.getControllingPassenger().getType().isContained(7ч.RAIDERS);
      boolean var2 = !(this.getRidingEntity() instanceof ьТ);
      this.goalSelector.setFlag(др$西.MOVE, var1);
      this.goalSelector.setFlag(др$西.JUMP, var1 && var2);
      this.goalSelector.setFlag(др$西.LOOK, var1);
      this.goalSelector.setFlag(др$西.TARGET, var1);
   }

   public static 西0$西 func_234297_m_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 100.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3)
         .createMutableAttribute(Эч.KNOCKBACK_RESISTANCE, 0.75)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 12.0)
         .createMutableAttribute(Эч.ATTACK_KNOCKBACK, 1.5)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 32.0);
   }
}
