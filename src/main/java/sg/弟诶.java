package sg;

import java.util.Random;

public class 弟诶 extends б4 implements Ащ, Чй, ЕЦ {
   Вг world;
   Random rand;
   boolean removed;

   public 弟诶(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      ЪЮ var2 = this.func_234616_v_();

      for (int var3 = 0; var3 < 32; var3++) {
         this.world
            .addParticle(
               ъН.PORTAL,
               this.getPosX(),
               this.getPosY() + this.rand.nextDouble() * 2.0,
               this.getPosZ(),
               this.rand.nextGaussian(),
               0.0,
               this.rand.nextGaussian()
            );
      }

      if (!this.world.isRemote && !this.removed) {
         if (var2 instanceof ГЕ) {
            ГЕ var5 = (ГЕ)var2;
            if (var5.connection.getNetworkManager().isChannelOpen() && var5.world == this.world && !var5.isSleeping()) {
               if (this.rand.nextFloat() < 0.05F && this.world.getGameRules().getBoolean(вЯ.DO_MOB_SPAWNING)) {
                  ыА var4 = (ыА)1Х.ENDERMITE.create(this.world);
                  var4.setSpawnedByPlayer(true);
                  var4.setLocationAndAngles(var2.getPosX(), var2.getPosY(), var2.getPosZ(), var2.rotationYaw, var2.rotationPitch);
                  this.world.addEntity(var4);
               }

               if (var2.isPassenger()) {
                  var2.stopRiding();
               }

               var2.setPositionAndUpdate(this.getPosX(), this.getPosY(), this.getPosZ());
               var2.fallDistance = 0.0F;
               var2.attackEntityFrom(ЪЭ.FALL, 5.0F);
            }
         } else if (var2 != null) {
            var2.setPositionAndUpdate(this.getPosX(), this.getPosY(), this.getPosZ());
            var2.fallDistance = 0.0F;
         }

         this.remove();
      }
   }

   @Override
   protected ф9 getDefaultItem() {
      return оТ.ENDER_PEARL;
   }

   @Override
   public ЪЮ changeDimension(Oм var1) {
      ЪЮ var2 = this.func_234616_v_();
      if (var2 != null && var2.world.getDimensionKey() != var1.getDimensionKey()) {
         this.setShooter((ЪЮ)null);
      }

      return super.changeDimension(var1);
   }

   public 弟诶(Вг var1, double var2, double var4, double var6) {
      super(1Х.ENDER_PEARL, var2, var4, var6, var1);
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      var1.getEntity().attackEntityFrom(ЪЭ.causeThrownDamage(this, this.func_234616_v_()), 0.0F);
   }

   @Override
   public void tick() {
      ЪЮ var1 = this.func_234616_v_();
      if (var1 instanceof М3 && !var1.isAlive()) {
         this.remove();
      } else {
         super.tick();
      }
   }

   public 弟诶(Вг var1, ск var2) {
      super(1Х.ENDER_PEARL, var2, var1);
   }
}
