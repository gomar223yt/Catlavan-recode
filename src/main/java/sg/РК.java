package sg;

public abstract class РК extends Щ7 implements Ащ, Чй {
   double accelerationX;
   double accelerationY;
   double accelerationZ;
   float rotationPitch;
   float rotationYaw;
   Вг world;

   public РК(1Х var1, ск var2, double var3, double var5, double var7, Вг var9) {
      this(var1, var2.getPosX(), var2.getPosY(), var2.getPosZ(), var3, var5, var7, var9);
      this.setShooter(var2);
      this.setRotation(var2.rotationYaw, var2.rotationPitch);
   }

   @Override
   public float getBrightness() {
      return 1.0F;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("power", 9)) {
         Мк var2 = var1.getList("power", 6);
         if (var2.size() == 3) {
            this.accelerationX = var2.getDouble(0);
            this.accelerationY = var2.getDouble(1);
            this.accelerationZ = var2.getDouble(2);
         }
      }
   }

   @Override
   protected boolean func_230298_a_(ЪЮ var1) {
      return super.func_230298_a_(var1) && !var1.noClip;
   }

   @Override
   protected void registerData() {
   }

   @Override
   public boolean canBeCollidedWith() {
      return true;
   }

   protected РК(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public float getCollisionBorderSize() {
      return 1.0F;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.put("power", this.newDoubleNBTList(new double[]{this.accelerationX, this.accelerationY, this.accelerationZ}));
   }

   protected Х5 getParticle() {
      return ъН.SMOKE;
   }

   protected float getMotionFactor() {
      return 0.95F;
   }

   @Override
   public Вя createSpawnPacket() {
      ЪЮ var1 = this.func_234616_v_();
      int var2 = var1 == null ? 0 : var1.getEntityId();
      return new хЩ(
         this.getEntityId(),
         this.getUniqueID(),
         this.getPosX(),
         this.getPosY(),
         this.getPosZ(),
         this.rotationPitch,
         this.rotationYaw,
         this.getType(),
         var2,
         new Ды(this.accelerationX, this.accelerationY, this.accelerationZ)
      );
   }

   public РК(1Х var1, double var2, double var4, double var6, double var8, double var10, double var12, Вг var14) {
      this(var1, var14);
      this.setLocationAndAngles(var2, var4, var6, this.rotationYaw, this.rotationPitch);
      this.recenterBoundingBox();
      double var15 = (double)УХ.sqrt(var8 * var8 + var10 * var10 + var12 * var12);
      if (var15 != 0.0) {
         this.accelerationX = var8 / var15 * 0.1;
         this.accelerationY = var10 / var15 * 0.1;
         this.accelerationZ = var12 / var15 * 0.1;
      }
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      double var3 = this.getBoundingBox().getAverageEdgeLength() * 4.0;
      if (Double.isNaN(var3)) {
         var3 = 4.0;
      }

      var3 *= 64.0;
      return var1 < var3 * var3;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         this.markVelocityChanged();
         ЪЮ var3 = var1.getTrueSource();
         if (var3 != null) {
            Ды var4 = var3.getLookVec();
            this.setMotion(var4);
            this.accelerationX = var4.x * 0.1;
            this.accelerationY = var4.y * 0.1;
            this.accelerationZ = var4.z * 0.1;
            this.setShooter(var3);
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void tick() {
      ЪЮ var1 = this.func_234616_v_();
      if (this.world.isRemote || (var1 == null || !var1.removed) && this.world.isBlockLoaded(this.getPosition())) {
         super.tick();
         if (this.isFireballFiery()) {
            this.setFire(1);
         }

         фУ var2 = Хя.func_234618_a_(this, this::func_230298_a_);
         if (var2.getType() != ч7.MISS) {
            this.onImpact(var2);
         }

         this.doBlockCollisions();
         Ды var3 = this.getMotion();
         double var4 = this.getPosX() + var3.x;
         double var6 = this.getPosY() + var3.y;
         double var8 = this.getPosZ() + var3.z;
         Хя.rotateTowardsMovement(this, 0.2F);
         float var10 = this.getMotionFactor();
         if (this.isInWater()) {
            for (int var11 = 0; var11 < 4; var11++) {
               float var12 = 0.25F;
               this.world.addParticle(ъН.BUBBLE, var4 - var3.x * 0.25, var6 - var3.y * 0.25, var8 - var3.z * 0.25, var3.x, var3.y, var3.z);
            }

            var10 = 0.8F;
         }

         this.setMotion(var3.add(this.accelerationX, this.accelerationY, this.accelerationZ).scale((double)var10));
         this.world.addParticle(this.getParticle(), var4, var6 + 0.5, var8, 0.0, 0.0, 0.0);
         this.setPosition(var4, var6, var8);
      } else {
         this.remove();
      }
   }

   protected boolean isFireballFiery() {
      return true;
   }
}
