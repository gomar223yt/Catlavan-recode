package sg;

import java.util.List;
import java.util.Random;

public class АР extends ЪЮ implements Ащ, Чй {
   boolean effectOnly;
   ГЕ caster;
   int lightningState;
   Вг world;
   Random rand;
   int boltLivingTime;
   long boltVertex;
   boolean ignoreFrustumCheck = true;

   public void setEffectOnly(boolean var1) {
      this.effectOnly = var1;
   }

   public void setCaster(ГЕ var1) {
      this.caster = var1;
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   @Override
   public void tick() {
      super.tick();
      if (this.lightningState == 2) {
         яl var1 = this.world.getDifficulty();
         if (var1 == яl.NORMAL || var1 == яl.HARD) {
            this.igniteBlocks(4);
         }

         this.world
            .playSound(
               (М3)null,
               this.getPosX(),
               this.getPosY(),
               this.getPosZ(),
               фы.ENTITY_LIGHTNING_BOLT_THUNDER,
               А衣.WEATHER,
               10000.0F,
               0.8F + this.rand.nextFloat() * 0.2F
            );
         this.world
            .playSound(
               (М3)null, this.getPosX(), this.getPosY(), this.getPosZ(), фы.ENTITY_LIGHTNING_BOLT_IMPACT, А衣.WEATHER, 2.0F, 0.5F + this.rand.nextFloat() * 0.2F
            );
      }

      this.lightningState--;
      if (this.lightningState < 0) {
         if (this.boltLivingTime == 0) {
            this.remove();
         } else if (this.lightningState < -this.rand.nextInt(10)) {
            this.boltLivingTime--;
            this.lightningState = 1;
            this.boltVertex = this.rand.nextLong();
            this.igniteBlocks(0);
         }
      }

      if (this.lightningState >= 0) {
         if (!(this.world instanceof Oм)) {
            this.world.setTimeLightningFlash(2);
         } else if (!this.effectOnly) {
            double var6 = 3.0;
            List var3 = this.world
               .getEntitiesInAABBexcluding(
                  this,
                  new эл(
                     this.getPosX() - 3.0, this.getPosY() - 3.0, this.getPosZ() - 3.0, this.getPosX() + 3.0, this.getPosY() + 6.0 + 3.0, this.getPosZ() + 3.0
                  ),
                  ЪЮ::isAlive
               );

            for (ЪЮ var5 : var3) {
               var5.func_241841_a((Oм)this.world, this);
            }

            if (this.caster != null) {
               Сl.CHANNELED_LIGHTNING.trigger(this.caster, var3);
            }
         }
      }
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      double var3 = 64.0 * getRenderDistanceWeight();
      return var1 < var3 * var3;
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
   }

   @Override
   protected void registerData() {
   }

   public АР(1Х var1, Вг var2) {
      super(var1, var2);
      this.lightningState = 2;
      this.boltVertex = this.rand.nextLong();
      this.boltLivingTime = this.rand.nextInt(3) + 1;
   }

   @Override
   public А衣 getSoundCategory() {
      return А衣.WEATHER;
   }

   private void igniteBlocks(int var1) {
      if (!this.effectOnly && !this.world.isRemote && this.world.getGameRules().getBoolean(вЯ.DO_FIRE_TICK)) {
         цМ var2 = this.getPosition();
         йщ var3 = ТК.getFireForPlacement(this.world, var2);
         if (this.world.getBlockState(var2).isAir() && var3.isValidPosition(this.world, var2)) {
            this.world.setBlockState(var2, var3);
         }

         for (int var4 = 0; var4 < var1; var4++) {
            цМ var5 = var2.add(this.rand.nextInt(3) - 1, this.rand.nextInt(3) - 1, this.rand.nextInt(3) - 1);
            var3 = ТК.getFireForPlacement(this.world, var5);
            if (this.world.getBlockState(var5).isAir() && var3.isValidPosition(this.world, var5)) {
               this.world.setBlockState(var5, var3);
            }
         }
      }
   }
}
