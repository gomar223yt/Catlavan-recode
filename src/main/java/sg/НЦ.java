package sg;

import java.util.Random;
import java.util.Map.Entry;

public class НЦ extends ЪЮ implements Ащ, Чй {
   int xpOrbHealth = 5;
   int xpOrbAge;
   int xpValue;
   Random rand;
   float rotationYaw;
   int delayBeforeCanPickup;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   Вг world;
   int xpTargetColor;
   int xpColor;
   М3 closestPlayer;
   boolean onGround;

   @Override
   public Вя createSpawnPacket() {
      return new тз(this);
   }

   @Override
   protected void doWaterSplashEffect() {
   }

   private int durabilityToXp(int var1) {
      return var1 / 2;
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   private void applyFloatMotion() {
      Ды var1 = this.getMotion();
      this.setMotion(var1.x * 0.99F, Math.min(var1.y + 5.0E-4F, 0.06F), var1.z * 0.99F);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      this.xpOrbHealth = var1.getShort("Health");
      this.xpOrbAge = var1.getShort("Age");
      this.xpValue = var1.getShort("Value");
   }

   @Override
   protected void registerData() {
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         this.markVelocityChanged();
         this.xpOrbHealth = (int)((float)this.xpOrbHealth - var2);
         if (this.xpOrbHealth <= 0) {
            this.remove();
         }

         return false;
      }
   }

   public НЦ(Вг var1, double var2, double var4, double var6, int var8) {
      this(1Х.EXPERIENCE_ORB, var1);
      this.setPosition(var2, var4, var6);
      this.rotationYaw = (float)(this.rand.nextDouble() * 360.0);
      this.setMotion((this.rand.nextDouble() * 0.2F - 0.1F) * 2.0, this.rand.nextDouble() * 0.2 * 2.0, (this.rand.nextDouble() * 0.2F - 0.1F) * 2.0);
      this.xpValue = var8;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.delayBeforeCanPickup > 0) {
         this.delayBeforeCanPickup--;
      }

      this.prevPosX = this.getPosX();
      this.prevPosY = this.getPosY();
      this.prevPosZ = this.getPosZ();
      if (this.areEyesInFluid(оI.WATER)) {
         this.applyFloatMotion();
      } else if (!this.hasNoGravity()) {
         this.setMotion(this.getMotion().add(0.0, -0.03, 0.0));
      }

      if (this.world.getFluidState(this.getPosition()).isTagged(оI.LAVA)) {
         this.setMotion(
            (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F), 0.2F, (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F)
         );
         this.playSound(фы.ENTITY_GENERIC_BURN, 0.4F, 2.0F + this.rand.nextFloat() * 0.4F);
      }

      if (!this.world.hasNoCollisions(this.getBoundingBox())) {
         this.pushOutOfBlocks(this.getPosX(), (this.getBoundingBox().minY + this.getBoundingBox().maxY) / 2.0, this.getPosZ());
      }

      double var1 = 8.0;
      if (this.xpTargetColor < this.xpColor - 20 + this.getEntityId() % 100) {
         if (this.closestPlayer == null || this.closestPlayer.getDistanceSq(this) > 64.0) {
            this.closestPlayer = this.world.getClosestPlayer(this, 8.0);
         }

         this.xpTargetColor = this.xpColor;
      }

      if (this.closestPlayer != null && this.closestPlayer.isSpectator()) {
         this.closestPlayer = null;
      }

      if (this.closestPlayer != null) {
         Ды var3 = new Ды(
            this.closestPlayer.getPosX() - this.getPosX(),
            this.closestPlayer.getPosY() + (double)this.closestPlayer.getEyeHeight() / 2.0 - this.getPosY(),
            this.closestPlayer.getPosZ() - this.getPosZ()
         );
         double var4 = var3.lengthSquared();
         if (var4 < 64.0) {
            double var6 = 1.0 - Math.sqrt(var4) / 8.0;
            this.setMotion(this.getMotion().add(var3.normalize().scale(var6 * var6 * 0.1)));
         }
      }

      this.move(弟А.SELF, this.getMotion());
      float var8 = 0.98F;
      if (this.onGround) {
         var8 = this.world.getBlockState(new цМ(this.getPosX(), this.getPosY() - 1.0, this.getPosZ())).getBlock().getSlipperiness() * 0.98F;
      }

      this.setMotion(this.getMotion().mul((double)var8, 0.98, (double)var8));
      if (this.onGround) {
         this.setMotion(this.getMotion().mul(1.0, -0.9, 1.0));
      }

      this.xpColor++;
      this.xpOrbAge++;
      if (this.xpOrbAge >= 6000) {
         this.remove();
      }
   }

   @Override
   public boolean canBeAttackedWithItem() {
      return false;
   }

   public static int getXPSplit(int var0) {
      if (var0 >= 2477) {
         return 2477;
      } else if (var0 >= 1237) {
         return 1237;
      } else if (var0 >= 617) {
         return 617;
      } else if (var0 >= 307) {
         return 307;
      } else if (var0 >= 149) {
         return 149;
      } else if (var0 >= 73) {
         return 73;
      } else if (var0 >= 37) {
         return 37;
      } else if (var0 >= 17) {
         return 17;
      } else if (var0 >= 7) {
         return 7;
      } else {
         return var0 >= 3 ? 3 : 1;
      }
   }

   public int getXpValue() {
      return this.xpValue;
   }

   @Override
   public void onCollideWithPlayer(М3 var1) {
      if (!this.world.isRemote && this.delayBeforeCanPickup == 0 && var1.xpCooldown == 0) {
         var1.xpCooldown = 2;
         var1.onItemPickup(this, 1);
         Entry var2 = ЯО.getRandomEquippedWithEnchantment(Пъ.MENDING, var1, мЕ::isDamaged);
         if (var2 != null) {
            мЕ var3 = (мЕ)var2.getValue();
            if (!var3.isEmpty() && var3.isDamaged()) {
               int var4 = Math.min(this.xpToDurability(this.xpValue), var3.getDamage());
               this.xpValue = this.xpValue - this.durabilityToXp(var4);
               var3.setDamage(var3.getDamage() - var4);
            }
         }

         if (this.xpValue > 0) {
            var1.giveExperiencePoints(this.xpValue);
         }

         this.remove();
      }
   }

   public int getTextureByXP() {
      if (this.xpValue >= 2477) {
         return 10;
      } else if (this.xpValue >= 1237) {
         return 9;
      } else if (this.xpValue >= 617) {
         return 8;
      } else if (this.xpValue >= 307) {
         return 7;
      } else if (this.xpValue >= 149) {
         return 6;
      } else if (this.xpValue >= 73) {
         return 5;
      } else if (this.xpValue >= 37) {
         return 4;
      } else if (this.xpValue >= 17) {
         return 3;
      } else if (this.xpValue >= 7) {
         return 2;
      } else {
         return this.xpValue >= 3 ? 1 : 0;
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      var1.putShort("Health", (short)this.xpOrbHealth);
      var1.putShort("Age", (short)this.xpOrbAge);
      var1.putShort("Value", (short)this.xpValue);
   }

   public НЦ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   private int xpToDurability(int var1) {
      return var1 * 2;
   }
}
