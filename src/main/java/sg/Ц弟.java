package sg;

import java.util.Random;

class Ц弟 extends др {
   _Г cat;
   цМ bedPos;
   М3 owner;
   int tickCounter;

   private boolean func_220805_g() {
      for (_Г var2 : this.cat.world.getEntitiesWithinAABB(_Г.class, new эл(this.bedPos).grow(2.0))) {
         if (var2 != this.cat && (var2.func_213416_eg() || var2.func_213409_eh())) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean shouldExecute() {
      if (!this.cat.isTamed()) {
         return false;
      } else if (this.cat.isSitting()) {
         return false;
      } else {
         ск var1 = this.cat.getOwner();
         if (var1 instanceof М3) {
            this.owner = (М3)var1;
            if (!var1.isSleeping()) {
               return false;
            }

            if (this.cat.getDistanceSq(this.owner) > 100.0) {
               return false;
            }

            цМ var2 = this.owner.getPosition();
            йщ var3 = this.cat.world.getBlockState(var2);
            if (var3.getBlock().isIn(Еи.BEDS)) {
               this.bedPos = var3.func_235903_d_(КI.HORIZONTAL_FACING).map(var1x -> var2.offset(var1x.getOpposite())).orElseGet(() -> new цМ(var2));
               return !this.func_220805_g();
            }
         }

         return false;
      }
   }

   @Override
   public void tick() {
      if (this.owner != null && this.bedPos != null) {
         this.cat.setSleeping(false);
         this.cat.getNavigator().tryMoveToXYZ((double)this.bedPos.getX(), (double)this.bedPos.getY(), (double)this.bedPos.getZ(), 1.1F);
         if (this.cat.getDistanceSq(this.owner) < 2.5) {
            this.tickCounter++;
            if (this.tickCounter > 16) {
               this.cat.func_213419_u(true);
               this.cat.func_213415_v(false);
            } else {
               this.cat.faceEntity(this.owner, 45.0F, 45.0F);
               this.cat.func_213415_v(true);
            }
         } else {
            this.cat.func_213419_u(false);
         }
      }
   }

   public Ц弟(_Г var1) {
      this.cat = var1;
   }

   private void func_220804_h() {
      Random var1 = this.cat.getRNG();
      цМ$Л var2 = new цМ$Л();
      var2.setPos(this.cat.getPosition());
      this.cat
         .attemptTeleport(
            (double)(var2.getX() + var1.nextInt(11) - 5), (double)(var2.getY() + var1.nextInt(5) - 2), (double)(var2.getZ() + var1.nextInt(11) - 5), false
         );
      var2.setPos(this.cat.getPosition());
      ЬО var3 = this.cat.world.getServer().getLootTableManager().getLootTableFromLocation(У2.GAMEPLAY_CAT_MORNING_GIFT);
      9O$ж var4 = new 9O$ж((Oм)this.cat.world)
         .withParameter(西т.field_237457_g_, this.cat.getPositionVec())
         .withParameter(西т.THIS_ENTITY, this.cat)
         .withRandom(var1);

      for (мЕ var6 : var3.generate(var4.build(0у.GIFT))) {
         this.cat
            .world
            .addEntity(
               new нр(
                  this.cat.world,
                  (double)var2.getX() - (double)УХ.sin(this.cat.renderYawOffset * (float) (Math.PI / 180.0)),
                  (double)var2.getY(),
                  (double)var2.getZ() + (double)УХ.cos(this.cat.renderYawOffset * (float) (Math.PI / 180.0)),
                  var6
               )
            );
      }
   }

   @Override
   public void resetTask() {
      this.cat.func_213419_u(false);
      float var1 = this.cat.world.func_242415_f(1.0F);
      if (this.owner.getSleepTimer() >= 100 && (double)var1 > 0.77 && (double)var1 < 0.8 && (double)this.cat.world.getRandom().nextFloat() < 0.7) {
         this.func_220804_h();
      }

      this.tickCounter = 0;
      this.cat.func_213415_v(false);
      this.cat.getNavigator().clearPath();
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.cat.isTamed() && !this.cat.isSitting() && this.owner != null && this.owner.isSleeping() && this.bedPos != null && !this.func_220805_g();
   }

   @Override
   public void startExecuting() {
      if (this.bedPos != null) {
         this.cat.setSleeping(false);
         this.cat.getNavigator().tryMoveToXYZ((double)this.bedPos.getX(), (double)this.bedPos.getY(), (double)this.bedPos.getZ(), 1.1F);
      }
   }
}
