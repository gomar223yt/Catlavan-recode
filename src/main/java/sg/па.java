package sg;

import catlavan.event.EventBus;
import catlavan.util.McContextHolder;
import catlavan.util.MutableVec2f;
import catlavan.util.Timer;
import catlavan.util.Vec3d;
import catlavan.util.Vec3dConsumer;
import java.util.OptionalInt;
import java.util.Random;

public class па extends Щ7 implements Ащ, Чй, ЕЦ {
   lЦ dataManager;
   чщ field_213895_d;
   чщ FIREWORK_ITEM;
   Вг world;
   ск boostedEntity;
   Timer timerUtil = new Timer();
   int fireworkAge;
   Random rand;
   int lifetime;
   чщ BOOSTED_ENTITY_ID;
   boolean collidedHorizontally;
   boolean noClip;
   boolean isAirBorne;

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   public boolean func_213889_i() {
      return (Boolean)this.dataManager.get(field_213895_d);
   }

   private boolean func_213894_l() {
      мЕ var1 = (мЕ)this.dataManager.get(FIREWORK_ITEM);
      ЛЛ var2 = var1.isEmpty() ? null : var1.getChildTag("Fireworks");
      Мк var3 = var2 != null ? var2.getList("Explosions", 10) : null;
      return var3 != null && !var3.isEmpty();
   }

   @Override
   public boolean canBeAttackedWithItem() {
      return false;
   }

   public па(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public па(Вг var1, ЪЮ var2, double var3, double var5, double var7, мЕ var9) {
      this(var1, var3, var5, var7, var9);
      this.setShooter(var2);
   }

   public па(Вг var1, double var2, double var4, double var6, мЕ var8) {
      super(1Х.FIREWORK_ROCKET, var1);
      this.fireworkAge = 0;
      this.setPosition(var2, var4, var6);
      byte var9 = 1;
      if (!var8.isEmpty() && var8.hasTag()) {
         this.dataManager.set(FIREWORK_ITEM, var8.copy());
         var9 += var8.getOrCreateChildTag("Fireworks").getByte("Flight");
      }

      this.setMotion(this.rand.nextGaussian() * 0.001, 0.05, this.rand.nextGaussian() * 0.001);
      this.lifetime = 10 * var9 + this.rand.nextInt(6) + this.rand.nextInt(7);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Life", this.fireworkAge);
      var1.putInt("LifeTime", this.lifetime);
      мЕ var2 = (мЕ)this.dataManager.get(FIREWORK_ITEM);
      if (!var2.isEmpty()) {
         var1.put("FireworksItem", var2.write(new ЛЛ()));
      }

      var1.putBoolean("ShotAtAngle", (Boolean)this.dataManager.get(field_213895_d));
   }

   public па(Вг var1, мЕ var2, ск var3) {
      this(var1, var3, var3.getPosX(), var3.getPosY(), var3.getPosZ(), var2);
      this.dataManager.set(BOOSTED_ENTITY_ID, OptionalInt.of(var3.getEntityId()));
      this.boostedEntity = var3;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.isAttachedToEntity()) {
         if (this.boostedEntity == null) {
            ((OptionalInt)this.dataManager.get(BOOSTED_ENTITY_ID)).ifPresent(var1x -> {
               ЪЮ var2x = this.world.getEntityByID(var1x);
               if (var2x instanceof ск) {
                  this.boostedEntity = (ск)var2x;
               }
            });
         }

         if (this.boostedEntity != null) {
            if (this.boostedEntity.isElytraFlying()) {
               MutableVec2f var1 = new MutableVec2f(1.5F, 1.5F);
               EventBus.post(var1);
               Ды var2 = this.boostedEntity.getLookVec();
               double var3 = 1.5;
               double var5 = 0.1;
               Ды var7 = this.boostedEntity.getMotion();
               this.boostedEntity
                  .setMotion(
                     var7.add(
                        var2.x * 0.1 + (var2.x * (double)var1.getX() - var7.x) * 0.5,
                        var2.y * 0.1 + (var2.y * (double)var1.getY() - var7.y) * 0.5,
                        var2.z * 0.1 + (var2.z * (double)var1.getX() - var7.z) * 0.5
                     )
                  );
            }

            this.setPosition(this.boostedEntity.getPosX(), this.boostedEntity.getPosY(), this.boostedEntity.getPosZ());
            this.setMotion(this.boostedEntity.getMotion());
         }
      } else {
         if (!this.func_213889_i()) {
            double var8 = this.collidedHorizontally ? 1.0 : 1.15;
            this.setMotion(this.getMotion().mul(var8, 1.0, var8).add(0.0, 0.04, 0.0));
         }

         Ды var9 = this.getMotion();
         this.move(弟А.SELF, var9);
         this.setMotion(var9);
      }

      фУ var10 = Хя.func_234618_a_(this, this::func_230298_a_);
      if (!this.noClip) {
         this.onImpact(var10);
         this.isAirBorne = true;
      }

      this.func_234617_x_();
      if (this.fireworkAge == 0 && !this.isSilent()) {
         this.world.playSound((М3)null, this.getPosX(), this.getPosY(), this.getPosZ(), фы.ENTITY_FIREWORK_ROCKET_LAUNCH, А衣.AMBIENT, 3.0F, 1.0F);
         if (this.boostedEntity != McContextHolder.mc.player) {
            Vec3dConsumer var11 = new Vec3dConsumer(this.getPosX(), this.getPosY(), this.getPosZ());
            EventBus.post(var11);
         }
      }

      this.fireworkAge++;
      if (this.world.isRemote && this.fireworkAge % 2 < 2) {
         this.world
            .addParticle(
               ъН.FIREWORK,
               this.getPosX(),
               this.getPosY() - 0.3,
               this.getPosZ(),
               this.rand.nextGaussian() * 0.05,
               -this.getMotion().y * 0.5,
               this.rand.nextGaussian() * 0.05
            );
         if (this.timerUtil.hasElapsed(100L) && this.boostedEntity != McContextHolder.mc.player) {
            Vec3d var12 = new Vec3d(this.getPosX(), this.getPosY(), this.getPosZ());
            EventBus.post(var12);
            this.timerUtil.reset();
         }
      }

      if (!this.world.isRemote && this.fireworkAge > this.lifetime) {
         this.func_213893_k();
      }
   }

   private void dealExplosionDamage() {
      float var1 = 0.0F;
      мЕ var2 = (мЕ)this.dataManager.get(FIREWORK_ITEM);
      ЛЛ var3 = var2.isEmpty() ? null : var2.getChildTag("Fireworks");
      Мк var4 = var3 != null ? var3.getList("Explosions", 10) : null;
      if (var4 != null && !var4.isEmpty()) {
         var1 = 5.0F + (float)(var4.size() * 2);
      }

      if (var1 > 0.0F) {
         if (this.boostedEntity != null) {
            this.boostedEntity.attackEntityFrom(ЪЭ.func_233548_a_(this, this.func_234616_v_()), 5.0F + (float)(var4.size() * 2));
         }

         double var5 = 5.0;
         Ды var7 = this.getPositionVec();

         for (ск var9 : this.world.getEntitiesWithinAABB(ск.class, this.getBoundingBox().grow(5.0))) {
            if (var9 != this.boostedEntity && !(this.getDistanceSq(var9) > 25.0)) {
               boolean var10 = false;

               for (int var11 = 0; var11 < 2; var11++) {
                  Ды var12 = new Ды(var9.getPosX(), var9.getPosYHeight(0.5 * (double)var11), var9.getPosZ());
                  8衣 var13 = this.world.rayTraceBlocks(new жФ(var7, var12, Тк.COLLIDER, Л.NONE, this));
                  if (var13.getType() == ч7.MISS) {
                     var10 = true;
                     break;
                  }
               }

               if (var10) {
                  float var14 = var1 * (float)Math.sqrt((5.0 - (double)this.getDistance(var9)) / 5.0);
                  var9.attackEntityFrom(ЪЭ.func_233548_a_(this, this.func_234616_v_()), var14);
               }
            }
         }
      }
   }

   private boolean isAttachedToEntity() {
      return ((OptionalInt)this.dataManager.get(BOOSTED_ENTITY_ID)).isPresent();
   }

   @Override
   public мЕ getItem() {
      мЕ var1 = (мЕ)this.dataManager.get(FIREWORK_ITEM);
      return var1.isEmpty() ? new мЕ(оТ.FIREWORK_ROCKET) : var1;
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 17 && this.world.isRemote) {
         if (!this.func_213894_l()) {
            for (int var2 = 0; var2 < this.rand.nextInt(3) + 2; var2++) {
               this.world
                  .addParticle(ъН.POOF, this.getPosX(), this.getPosY(), this.getPosZ(), this.rand.nextGaussian() * 0.05, 0.005, this.rand.nextGaussian() * 0.05);
            }
         } else {
            мЕ var5 = (мЕ)this.dataManager.get(FIREWORK_ITEM);
            ЛЛ var3 = var5.isEmpty() ? null : var5.getChildTag("Fireworks");
            Ды var4 = this.getMotion();
            this.world.makeFireworks(this.getPosX(), this.getPosY(), this.getPosZ(), var4.x, var4.y, var4.z, var3);
         }
      }

      super.handleStatusUpdate(var1);
   }

   @Override
   protected void registerData() {
      this.dataManager.register(FIREWORK_ITEM, мЕ.EMPTY);
      this.dataManager.register(BOOSTED_ENTITY_ID, OptionalInt.empty());
      this.dataManager.register(field_213895_d, false);
   }

   @Override
   protected void func_230299_a_(8衣 var1) {
      цМ var2 = new цМ(var1.getPos());
      this.world.getBlockState(var2).onEntityCollision(this.world, var2, this);
      if (!this.world.isRemote() && this.func_213894_l()) {
         this.func_213893_k();
      }

      super.func_230299_a_(var1);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.fireworkAge = var1.getInt("Life");
      this.lifetime = var1.getInt("LifeTime");
      мЕ var2 = мЕ.read(var1.getCompound("FireworksItem"));
      if (!var2.isEmpty()) {
         this.dataManager.set(FIREWORK_ITEM, var2);
      }

      if (var1.contains("ShotAtAngle")) {
         this.dataManager.set(field_213895_d, var1.getBoolean("ShotAtAngle"));
      }
   }

   public па(Вг var1, мЕ var2, double var3, double var5, double var7, boolean var9) {
      this(var1, var3, var5, var7, var2);
      this.dataManager.set(field_213895_d, var9);
   }

   public static void Л0诶() {
      FIREWORK_ITEM = lЦ.createKey(па.class, КМ.ITEMSTACK);
      BOOSTED_ENTITY_ID = lЦ.createKey(па.class, КМ.OPTIONAL_VARINT);
      field_213895_d = lЦ.createKey(па.class, КМ.BOOLEAN);
   }

   public па(Вг var1, мЕ var2, ЪЮ var3, double var4, double var6, double var8, boolean var10) {
      this(var1, var2, var4, var6, var8, var10);
      this.setShooter(var3);
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      if (!this.world.isRemote) {
         this.func_213893_k();
      }
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      return var1 < 4096.0 && !this.isAttachedToEntity();
   }

   @Override
   public boolean isInRangeToRender3d(double var1, double var3, double var5) {
      return super.isInRangeToRender3d(var1, var3, var5) && !this.isAttachedToEntity();
   }

   private void func_213893_k() {
      this.world.setEntityState(this, (byte)17);
      this.dealExplosionDamage();
      this.remove();
   }
}
