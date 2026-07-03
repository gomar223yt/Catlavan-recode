package sg;

public class рэ extends ЪЮ implements Ащ, Чй {
   int fuse = 80;
   lЦ dataManager;
   чщ FUSE;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   ск tntPlacedBy;
   boolean preventEntitySpawning = true;
   Вг world;
   boolean onGround;
   boolean removed;

   public int getFuse() {
      return this.fuse;
   }

   @Override
   protected float getEyeHeight(衣й var1, оР var2) {
      return 0.15F;
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   @Override
   protected void registerData() {
      this.dataManager.register(FUSE, 80);
   }

   public рэ(Вг var1, double var2, double var4, double var6, ск var8) {
      this(1Х.TNT, var1);
      this.setPosition(var2, var4, var6);
      double var9 = var1.rand.nextDouble() * (float) (Math.PI * 2);
      this.setMotion(-Math.sin(var9) * 0.02, 0.2F, -Math.cos(var9) * 0.02);
      this.setFuse(80);
      this.prevPosX = var2;
      this.prevPosY = var4;
      this.prevPosZ = var6;
      this.tntPlacedBy = var8;
   }

   public рэ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   public ск getTntPlacedBy() {
      return this.tntPlacedBy;
   }

   public void setFuse(int var1) {
      this.dataManager.set(FUSE, var1);
      this.fuse = var1;
   }

   public int getFuseDataManager() {
      return (Integer)this.dataManager.get(FUSE);
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      this.setFuse(var1.getShort("Fuse"));
   }

   private void explode() {
      float var1 = 4.0F;
      this.world.createExplosion(this, this.getPosX(), this.getPosYHeight(0.0625), this.getPosZ(), 4.0F, х.BREAK);
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      var1.putShort("Fuse", (short)this.getFuse());
   }

   public static void шД() {
      FUSE = lЦ.createKey(рэ.class, КМ.VARINT);
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (FUSE.equals(var1)) {
         this.fuse = this.getFuseDataManager();
      }
   }

   @Override
   public void tick() {
      if (!this.hasNoGravity()) {
         this.setMotion(this.getMotion().add(0.0, -0.04, 0.0));
      }

      this.move(弟А.SELF, this.getMotion());
      this.setMotion(this.getMotion().scale(0.98));
      if (this.onGround) {
         this.setMotion(this.getMotion().mul(0.7, -0.5, 0.7));
      }

      this.fuse--;
      if (this.fuse <= 0) {
         this.remove();
         if (!this.world.isRemote) {
            this.explode();
         }
      } else {
         this.func_233566_aG_();
         if (this.world.isRemote) {
            this.world.addParticle(ъН.SMOKE, this.getPosX(), this.getPosY() + 0.5, this.getPosZ(), 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   public boolean canBeCollidedWith() {
      return !this.removed;
   }
}
