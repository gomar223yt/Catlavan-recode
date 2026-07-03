package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;

public class 9п extends Щ7 implements Ащ, Чй {
   弟l direction;
   ЪЮ target;
   int steps;
   double targetDeltaX;
   double targetDeltaY;
   double targetDeltaZ;
   Вг world;
   UUID targetUniqueId;
   float rotationYaw;
   float rotationPitch;
   Random rand;
   boolean isAirBorne;
   boolean noClip = true;

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      return var1 < 16384.0;
   }

   private void setDirection(弟l var1) {
      this.direction = var1;
   }

   @Override
   public А衣 getSoundCategory() {
      return А衣.HOSTILE;
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.target != null) {
         var1.putUniqueId("Target", this.target.getUniqueID());
      }

      if (this.direction != null) {
         var1.putInt("Dir", this.direction.getIndex());
      }

      var1.putInt("Steps", this.steps);
      var1.putDouble("TXD", this.targetDeltaX);
      var1.putDouble("TYD", this.targetDeltaY);
      var1.putDouble("TZD", this.targetDeltaZ);
   }

   @Override
   protected void func_230299_a_(8衣 var1) {
      super.func_230299_a_(var1);
      ((Oм)this.world).spawnParticle(ъН.EXPLOSION, this.getPosX(), this.getPosY(), this.getPosZ(), 2, 0.2, 0.2, 0.2, 0.0);
      this.playSound(фы.ENTITY_SHULKER_BULLET_HIT, 1.0F, 1.0F);
   }

   @Override
   public void tick() {
      super.tick();
      if (!this.world.isRemote) {
         if (this.target == null && this.targetUniqueId != null) {
            this.target = ((Oм)this.world).getEntityByUuid(this.targetUniqueId);
            if (this.target == null) {
               this.targetUniqueId = null;
            }
         }

         if (this.target == null || !this.target.isAlive() || this.target instanceof М3 && ((М3)this.target).isSpectator()) {
            if (!this.hasNoGravity()) {
               this.setMotion(this.getMotion().add(0.0, -0.04, 0.0));
            }
         } else {
            this.targetDeltaX = УХ.clamp(this.targetDeltaX * 1.025, -1.0, 1.0);
            this.targetDeltaY = УХ.clamp(this.targetDeltaY * 1.025, -1.0, 1.0);
            this.targetDeltaZ = УХ.clamp(this.targetDeltaZ * 1.025, -1.0, 1.0);
            Ды var1 = this.getMotion();
            this.setMotion(var1.add((this.targetDeltaX - var1.x) * 0.2, (this.targetDeltaY - var1.y) * 0.2, (this.targetDeltaZ - var1.z) * 0.2));
         }

         фУ var5 = Хя.func_234618_a_(this, this::func_230298_a_);
         if (var5.getType() != ч7.MISS) {
            this.onImpact(var5);
         }
      }

      this.doBlockCollisions();
      Ды var6 = this.getMotion();
      this.setPosition(this.getPosX() + var6.x, this.getPosY() + var6.y, this.getPosZ() + var6.z);
      Хя.rotateTowardsMovement(this, 0.5F);
      if (this.world.isRemote) {
         this.world.addParticle(ъН.END_ROD, this.getPosX() - var6.x, this.getPosY() - var6.y + 0.15, this.getPosZ() - var6.z, 0.0, 0.0, 0.0);
      } else if (this.target != null && !this.target.removed) {
         if (this.steps > 0) {
            this.steps--;
            if (this.steps == 0) {
               this.selectNextMoveDirection(this.direction == null ? null : this.direction.getAxis());
            }
         }

         if (this.direction != null) {
            цМ var2 = this.getPosition();
            弟l$ы var3 = this.direction.getAxis();
            if (this.world.isTopSolid(var2.offset(this.direction), this)) {
               this.selectNextMoveDirection(var3);
            } else {
               цМ var4 = this.target.getPosition();
               if (var3 == 弟l$ы.X && var2.getX() == var4.getX() || var3 == 弟l$ы.Z && var2.getZ() == var4.getZ() || var3 == 弟l$ы.Y && var2.getY() == var4.getY()
                  )
                {
                  this.selectNextMoveDirection(var3);
               }
            }
         }
      }
   }

   @Override
   public boolean canBeCollidedWith() {
      return true;
   }

   public _п/* $VF was: 9п*/(Вг var1, ск var2, ЪЮ var3, 弟l$ы var4) {
      this(1Х.SHULKER_BULLET, var1);
      this.setShooter(var2);
      цМ var5 = var2.getPosition();
      double var6 = (double)var5.getX() + 0.5;
      double var8 = (double)var5.getY() + 0.5;
      double var10 = (double)var5.getZ() + 0.5;
      this.setLocationAndAngles(var6, var8, var10, this.rotationYaw, this.rotationPitch);
      this.target = var3;
      this.direction = 弟l.UP;
      this.selectNextMoveDirection(var4);
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      this.remove();
   }

   @Override
   protected void registerData() {
   }

   @Override
   public void checkDespawn() {
      if (this.world.getDifficulty() == яl.PEACEFUL) {
         this.remove();
      }
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      ЪЮ var2 = var1.getEntity();
      ЪЮ var3 = this.func_234616_v_();
      ск var4 = var3 instanceof ск ? (ск)var3 : null;
      boolean var5 = var2.attackEntityFrom(ЪЭ.causeIndirectDamage(this, var4).setProjectile(), 4.0F);
      if (var5) {
         this.applyEnchantments(var4, var2);
         if (var2 instanceof ск) {
            ((ск)var2).addPotionEffect(new хЛ(кЕ.LEVITATION, 200));
         }
      }
   }

   private void selectNextMoveDirection(弟l$ы var1) {
      double var2 = 0.5;
      цМ var4;
      if (this.target == null) {
         var4 = this.getPosition().down();
      } else {
         var2 = (double)this.target.getHeight() * 0.5;
         var4 = new цМ(this.target.getPosX(), this.target.getPosY() + var2, this.target.getPosZ());
      }

      double var5 = (double)var4.getX() + 0.5;
      double var7 = (double)var4.getY() + var2;
      double var9 = (double)var4.getZ() + 0.5;
      弟l var11 = null;
      if (!var4.withinDistance(this.getPositionVec(), 2.0)) {
         цМ var12 = this.getPosition();
         ArrayList var13 = Lists.newArrayList();
         if (var1 != 弟l$ы.X) {
            if (var12.getX() < var4.getX() && this.world.isAirBlock(var12.east())) {
               var13.add(弟l.EAST);
            } else if (var12.getX() > var4.getX() && this.world.isAirBlock(var12.west())) {
               var13.add(弟l.WEST);
            }
         }

         if (var1 != 弟l$ы.Y) {
            if (var12.getY() < var4.getY() && this.world.isAirBlock(var12.up())) {
               var13.add(弟l.UP);
            } else if (var12.getY() > var4.getY() && this.world.isAirBlock(var12.down())) {
               var13.add(弟l.DOWN);
            }
         }

         if (var1 != 弟l$ы.Z) {
            if (var12.getZ() < var4.getZ() && this.world.isAirBlock(var12.south())) {
               var13.add(弟l.SOUTH);
            } else if (var12.getZ() > var4.getZ() && this.world.isAirBlock(var12.north())) {
               var13.add(弟l.NORTH);
            }
         }

         var11 = 弟l.getRandomDirection(this.rand);
         if (var13.isEmpty()) {
            for (int var14 = 5; !this.world.isAirBlock(var12.offset(var11)) && var14 > 0; var14--) {
               var11 = 弟l.getRandomDirection(this.rand);
            }
         } else {
            var11 = (弟l)var13.get(this.rand.nextInt(var13.size()));
         }

         var5 = this.getPosX() + (double)var11.getXOffset();
         var7 = this.getPosY() + (double)var11.getYOffset();
         var9 = this.getPosZ() + (double)var11.getZOffset();
      }

      this.setDirection(var11);
      double var20 = var5 - this.getPosX();
      double var21 = var7 - this.getPosY();
      double var16 = var9 - this.getPosZ();
      double var18 = (double)УХ.sqrt(var20 * var20 + var21 * var21 + var16 * var16);
      if (var18 == 0.0) {
         this.targetDeltaX = 0.0;
         this.targetDeltaY = 0.0;
         this.targetDeltaZ = 0.0;
      } else {
         this.targetDeltaX = var20 / var18 * 0.15;
         this.targetDeltaY = var21 / var18 * 0.15;
         this.targetDeltaZ = var16 / var18 * 0.15;
      }

      this.isAirBorne = true;
      this.steps = 10 + this.rand.nextInt(5) * 10;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (!this.world.isRemote) {
         this.playSound(фы.ENTITY_SHULKER_BULLET_HURT, 1.0F, 1.0F);
         ((Oм)this.world).spawnParticle(ъН.CRIT, this.getPosX(), this.getPosY(), this.getPosZ(), 15, 0.2, 0.2, 0.2, 0.0);
         this.remove();
      }

      return true;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.steps = var1.getInt("Steps");
      this.targetDeltaX = var1.getDouble("TXD");
      this.targetDeltaY = var1.getDouble("TYD");
      this.targetDeltaZ = var1.getDouble("TZD");
      if (var1.contains("Dir", 99)) {
         this.direction = 弟l.byIndex(var1.getInt("Dir"));
      }

      if (var1.hasUniqueId("Target")) {
         this.targetUniqueId = var1.getUniqueId("Target");
      }
   }

   @Override
   public float getBrightness() {
      return 1.0F;
   }

   @Override
   public boolean isBurning() {
      return false;
   }

   public _п/* $VF was: 9п*/(Вг var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(1Х.SHULKER_BULLET, var1);
      this.setLocationAndAngles(var2, var4, var6, this.rotationYaw, this.rotationPitch);
      this.setMotion(var8, var10, var12);
   }

   public _п/* $VF was: 9п*/(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected boolean func_230298_a_(ЪЮ var1) {
      return super.func_230298_a_(var1) && !var1.noClip;
   }
}
