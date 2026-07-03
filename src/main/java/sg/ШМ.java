package sg;

import java.util.Random;
import java.util.UUID;

public class ШМ extends ЪЮ implements Ащ, Чй {
   ск caster;
   UUID casterUuid;
   int lifeTicks = 22;
   int warmupDelayTicks;
   float rotationYaw;
   Вг world;
   boolean clientSideAttackStarted;
   Random rand;
   boolean sentSpikeEvent;

   public void setCaster(ск var1) {
      this.caster = var1;
      this.casterUuid = var1 == null ? null : var1.getUniqueID();
   }

   public ШМ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      this.warmupDelayTicks = var1.getInt("Warmup");
      if (var1.hasUniqueId("Owner")) {
         this.casterUuid = var1.getUniqueId("Owner");
      }
   }

   public ШМ(Вг var1, double var2, double var4, double var6, float var8, int var9, ск var10) {
      this(1Х.EVOKER_FANGS, var1);
      this.warmupDelayTicks = var9;
      this.setCaster(var10);
      this.rotationYaw = var8 * (180.0F / (float)Math.PI);
      this.setPosition(var2, var4, var6);
   }

   public ск getCaster() {
      if (this.caster == null && this.casterUuid != null && this.world instanceof Oм) {
         ЪЮ var1 = ((Oм)this.world).getEntityByUuid(this.casterUuid);
         if (var1 instanceof ск) {
            this.caster = (ск)var1;
         }
      }

      return this.caster;
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      super.handleStatusUpdate(var1);
      if (var1 == 4) {
         this.clientSideAttackStarted = true;
         if (!this.isSilent()) {
            this.world
               .playSound(
                  this.getPosX(),
                  this.getPosY(),
                  this.getPosZ(),
                  фы.ENTITY_EVOKER_FANGS_ATTACK,
                  this.getSoundCategory(),
                  1.0F,
                  this.rand.nextFloat() * 0.2F + 0.85F,
                  false
               );
         }
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.world.isRemote) {
         if (this.clientSideAttackStarted) {
            this.lifeTicks--;
            if (this.lifeTicks == 14) {
               for (int var1 = 0; var1 < 12; var1++) {
                  double var2 = this.getPosX() + (this.rand.nextDouble() * 2.0 - 1.0) * (double)this.getWidth() * 0.5;
                  double var4 = this.getPosY() + 0.05 + this.rand.nextDouble();
                  double var6 = this.getPosZ() + (this.rand.nextDouble() * 2.0 - 1.0) * (double)this.getWidth() * 0.5;
                  double var8 = (this.rand.nextDouble() * 2.0 - 1.0) * 0.3;
                  double var10 = 0.3 + this.rand.nextDouble() * 0.3;
                  double var12 = (this.rand.nextDouble() * 2.0 - 1.0) * 0.3;
                  this.world.addParticle(ъН.CRIT, var2, var4 + 1.0, var6, var8, var10, var12);
               }
            }
         }
      } else if (--this.warmupDelayTicks < 0) {
         if (this.warmupDelayTicks == -8) {
            for (ск var15 : this.world.getEntitiesWithinAABB(ск.class, this.getBoundingBox().grow(0.2, 0.0, 0.2))) {
               this.damage(var15);
            }
         }

         if (!this.sentSpikeEvent) {
            this.world.setEntityState(this, (byte)4);
            this.sentSpikeEvent = true;
         }

         if (--this.lifeTicks < 0) {
            this.remove();
         }
      }
   }

   public float getAnimationProgress(float var1) {
      if (!this.clientSideAttackStarted) {
         return 0.0F;
      } else {
         int var2 = this.lifeTicks - 2;
         return var2 <= 0 ? 1.0F : 1.0F - ((float)var2 - var1) / 20.0F;
      }
   }

   @Override
   protected void registerData() {
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      var1.putInt("Warmup", this.warmupDelayTicks);
      if (this.casterUuid != null) {
         var1.putUniqueId("Owner", this.casterUuid);
      }
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   private void damage(ск var1) {
      ск var2 = this.getCaster();
      if (var1.isAlive() && !var1.isInvulnerable() && var1 != var2) {
         if (var2 == null) {
            var1.attackEntityFrom(ЪЭ.MAGIC, 6.0F);
         } else {
            if (var2.isOnSameTeam(var1)) {
               return;
            }

            var1.attackEntityFrom(ЪЭ.causeIndirectMagicDamage(this, var2), 6.0F);
         }
      }
   }
}
