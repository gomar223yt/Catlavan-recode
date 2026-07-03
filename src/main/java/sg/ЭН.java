package sg;

import java.util.Random;

public class ЭН extends ЪЮ implements Ащ, Чй, ЕЦ {
   чщ field_213864_b;
   double targetX;
   double targetZ;
   double targetY;
   int despawnTimer;
   Random rand;
   boolean shatterOrDrop;
   float prevRotationPitch;
   float prevRotationYaw;
   float rotationYaw;
   float rotationPitch;
   Вг world;

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   @Override
   public boolean canBeAttackedWithItem() {
      return false;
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
   public void readAdditional(ЛЛ var1) {
      мЕ var2 = мЕ.read(var1.getCompound("Item"));
      this.func_213863_b(var2);
   }

   public void func_213863_b(мЕ var1) {
      if (var1.getItem() != оТ.ENDER_EYE || var1.hasTag()) {
         this.getDataManager().set(field_213864_b, (мЕ)诶У.make(var1.copy(), var0 -> var0.setCount(1)));
      }
   }

   private мЕ func_213861_i() {
      return (мЕ)this.getDataManager().get(field_213864_b);
   }

   @Override
   public float getBrightness() {
      return 1.0F;
   }

   public ЭН(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public void moveTowards(цМ var1) {
      double var2 = (double)var1.getX();
      int var4 = var1.getY();
      double var5 = (double)var1.getZ();
      double var7 = var2 - this.getPosX();
      double var9 = var5 - this.getPosZ();
      float var11 = УХ.sqrt(var7 * var7 + var9 * var9);
      if (var11 > 12.0F) {
         this.targetX = this.getPosX() + var7 / (double)var11 * 12.0;
         this.targetZ = this.getPosZ() + var9 / (double)var11 * 12.0;
         this.targetY = this.getPosY() + 8.0;
      } else {
         this.targetX = var2;
         this.targetY = (double)var4;
         this.targetZ = var5;
      }

      this.despawnTimer = 0;
      this.shatterOrDrop = this.rand.nextInt(5) > 0;
   }

   public static void Ир() {
      field_213864_b = lЦ.createKey(ЭН.class, КМ.ITEMSTACK);
   }

   @Override
   public void setVelocity(double var1, double var3, double var5) {
      this.setMotion(var1, var3, var5);
      if (this.prevRotationPitch == 0.0F && this.prevRotationYaw == 0.0F) {
         float var7 = УХ.sqrt(var1 * var1 + var5 * var5);
         this.rotationYaw = (float)(УХ.atan2(var1, var5) * 180.0F / (float)Math.PI);
         this.rotationPitch = (float)(УХ.atan2(var3, (double)var7) * 180.0F / (float)Math.PI);
         this.prevRotationYaw = this.rotationYaw;
         this.prevRotationPitch = this.rotationPitch;
      }
   }

   @Override
   protected void registerData() {
      this.getDataManager().register(field_213864_b, мЕ.EMPTY);
   }

   @Override
   public void tick() {
      super.tick();
      Ды var1 = this.getMotion();
      double var2 = this.getPosX() + var1.x;
      double var4 = this.getPosY() + var1.y;
      double var6 = this.getPosZ() + var1.z;
      float var8 = УХ.sqrt(horizontalMag(var1));
      this.rotationPitch = Щ7.func_234614_e_(this.prevRotationPitch, (float)(УХ.atan2(var1.y, (double)var8) * 180.0F / (float)Math.PI));
      this.rotationYaw = Щ7.func_234614_e_(this.prevRotationYaw, (float)(УХ.atan2(var1.x, var1.z) * 180.0F / (float)Math.PI));
      if (!this.world.isRemote) {
         double var9 = this.targetX - var2;
         double var11 = this.targetZ - var6;
         float var13 = (float)Math.sqrt(var9 * var9 + var11 * var11);
         float var14 = (float)УХ.atan2(var11, var9);
         double var15 = УХ.lerp(0.0025, (double)var8, (double)var13);
         double var17 = var1.y;
         if (var13 < 1.0F) {
            var15 *= 0.8;
            var17 *= 0.8;
         }

         int var19 = this.getPosY() < this.targetY ? 1 : -1;
         var1 = new Ды(Math.cos((double)var14) * var15, var17 + ((double)var19 - var17) * 0.015F, Math.sin((double)var14) * var15);
         this.setMotion(var1);
      }

      float var20 = 0.25F;
      if (this.isInWater()) {
         for (int var10 = 0; var10 < 4; var10++) {
            this.world.addParticle(ъН.BUBBLE, var2 - var1.x * 0.25, var4 - var1.y * 0.25, var6 - var1.z * 0.25, var1.x, var1.y, var1.z);
         }
      } else {
         this.world
            .addParticle(
               ъН.PORTAL,
               var2 - var1.x * 0.25 + this.rand.nextDouble() * 0.6 - 0.3,
               var4 - var1.y * 0.25 - 0.5,
               var6 - var1.z * 0.25 + this.rand.nextDouble() * 0.6 - 0.3,
               var1.x,
               var1.y,
               var1.z
            );
      }

      if (!this.world.isRemote) {
         this.setPosition(var2, var4, var6);
         this.despawnTimer++;
         if (this.despawnTimer > 80 && !this.world.isRemote) {
            this.playSound(фы.ENTITY_ENDER_EYE_DEATH, 1.0F, 1.0F);
            this.remove();
            if (this.shatterOrDrop) {
               this.world.addEntity(new нр(this.world, this.getPosX(), this.getPosY(), this.getPosZ(), this.getItem()));
            } else {
               this.world.playEvent(2003, this.getPosition(), 0);
            }
         }
      } else {
         this.setRawPosition(var2, var4, var6);
      }
   }

   public ЭН(Вг var1, double var2, double var4, double var6) {
      this(1Х.EYE_OF_ENDER, var1);
      this.despawnTimer = 0;
      this.setPosition(var2, var4, var6);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      мЕ var2 = this.func_213861_i();
      if (!var2.isEmpty()) {
         var1.put("Item", var2.write(new ЛЛ()));
      }
   }

   @Override
   public мЕ getItem() {
      мЕ var1 = this.func_213861_i();
      return var1.isEmpty() ? new мЕ(оТ.ENDER_EYE) : var1;
   }
}
