package sg;

import java.util.function.Predicate;
import org.apache.commons.lang3.Validate;

public abstract class ьэ extends ЪЮ implements Ащ, Чй {
   弟l facingDirection = 弟l.SOUTH;
   Вг world;
   цМ hangingPosition;
   float rotationYaw;
   float prevRotationYaw;
   Predicate IS_HANGING_ENTITY;
   boolean isAirBorne;
   boolean removed;
   int tickCounter1;

   protected ьэ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public void recalculateSize() {
   }

   @Override
   public boolean hitByEntity(ЪЮ var1) {
      if (var1 instanceof М3) {
         М3 var2 = (М3)var1;
         return !this.world.isBlockModifiable(var2, this.hangingPosition) ? true : this.attackEntityFrom(ЪЭ.causePlayerDamage(var2), 0.0F);
      } else {
         return false;
      }
   }

   protected void updateFacingWithBoundingBox(弟l var1) {
      Validate.notNull(var1);
      Validate.isTrue(var1.getAxis().isHorizontal());
      this.facingDirection = var1;
      this.rotationYaw = (float)(this.facingDirection.getHorizontalIndex() * 90);
      this.prevRotationYaw = this.rotationYaw;
      this.updateBoundingBox();
   }

   public цМ getHangingPosition() {
      return this.hangingPosition;
   }

   @Override
   protected void registerData() {
   }

   private double offs(int var1) {
      return var1 % 32 == 0 ? 0.5 : 0.0;
   }

   public abstract void playPlaceSound();

   @Override
   public void func_241841_a(Oм var1, АР var2) {
   }

   protected ьэ(1Х var1, Вг var2, цМ var3) {
      this(var1, var2);
      this.hangingPosition = var3;
   }

   protected void updateBoundingBox() {
      if (this.facingDirection != null) {
         double var1 = (double)this.hangingPosition.getX() + 0.5;
         double var3 = (double)this.hangingPosition.getY() + 0.5;
         double var5 = (double)this.hangingPosition.getZ() + 0.5;
         double var7 = 0.46875;
         double var9 = this.offs(this.getWidthPixels());
         double var11 = this.offs(this.getHeightPixels());
         var1 -= (double)this.facingDirection.getXOffset() * 0.46875;
         var5 -= (double)this.facingDirection.getZOffset() * 0.46875;
         var3 += var11;
         弟l var13 = this.facingDirection.rotateYCCW();
         var1 += var9 * (double)var13.getXOffset();
         var5 += var9 * (double)var13.getZOffset();
         this.setRawPosition(var1, var3, var5);
         double var14 = (double)this.getWidthPixels();
         double var16 = (double)this.getHeightPixels();
         double var18 = (double)this.getWidthPixels();
         if (this.facingDirection.getAxis() == 弟l$ы.Z) {
            var18 = 1.0;
         } else {
            var14 = 1.0;
         }

         var14 /= 32.0;
         var16 /= 32.0;
         var18 /= 32.0;
         this.setBoundingBox(new эл(var1 - var14, var3 - var16, var5 - var18, var1 + var14, var3 + var16, var5 + var18));
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      this.hangingPosition = new цМ(var1.getInt("TileX"), var1.getInt("TileY"), var1.getInt("TileZ"));
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      цМ var2 = this.getHangingPosition();
      var1.putInt("TileX", var2.getX());
      var1.putInt("TileY", var2.getY());
      var1.putInt("TileZ", var2.getZ());
   }

   public abstract void onBroken(ЪЮ var1);

   @Override
   public нр entityDropItem(мЕ var1, float var2) {
      нр var3 = new нр(
         this.world,
         this.getPosX() + (double)((float)this.facingDirection.getXOffset() * 0.15F),
         this.getPosY() + (double)var2,
         this.getPosZ() + (double)((float)this.facingDirection.getZOffset() * 0.15F),
         var1
      );
      var3.setDefaultPickupDelay();
      this.world.addEntity(var3);
      return var3;
   }

   public static void Х必Г() {
      IS_HANGING_ENTITY = var0 -> var0 instanceof ьэ;
   }

   public boolean onValidSurface() {
      if (!this.world.hasNoCollisions(this)) {
         return false;
      } else {
         int var1 = Math.max(1, this.getWidthPixels() / 16);
         int var2 = Math.max(1, this.getHeightPixels() / 16);
         цМ var3 = this.hangingPosition.offset(this.facingDirection.getOpposite());
         弟l var4 = this.facingDirection.rotateYCCW();
         цМ$Л var5 = new цМ$Л();

         for (int var6 = 0; var6 < var1; var6++) {
            for (int var7 = 0; var7 < var2; var7++) {
               int var8 = (var1 - 1) / -2;
               int var9 = (var2 - 1) / -2;
               var5.setPos(var3).move(var4, var6 + var8).move(弟l.UP, var7 + var9);
               йщ var10 = this.world.getBlockState(var5);
               if (!var10.getMaterial().isSolid() && !2Ж.isDiode(var10)) {
                  return false;
               }
            }
         }

         return this.world.getEntitiesInAABBexcluding(this, this.getBoundingBox(), IS_HANGING_ENTITY).isEmpty();
      }
   }

   @Override
   public boolean canBeCollidedWith() {
      return true;
   }

   public abstract int getHeightPixels();

   @Override
   public void setPosition(double var1, double var3, double var5) {
      this.hangingPosition = new цМ(var1, var3, var5);
      this.updateBoundingBox();
      this.isAirBorne = true;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public float getRotatedYaw(Х9 var1) {
      if (this.facingDirection.getAxis() != 弟l$ы.Y) {
         switch (1ъ.$SwitchMap$net$minecraft$util$Rotation[var1.ordinal()]) {
            case 1:
               this.facingDirection = this.facingDirection.getOpposite();
               break;
            case 2:
               this.facingDirection = this.facingDirection.rotateYCCW();
               break;
            case 3:
               this.facingDirection = this.facingDirection.rotateY();
         }
      }

      float var2 = УХ.wrapDegrees(this.rotationYaw);
      switch (1ъ.$SwitchMap$net$minecraft$util$Rotation[var1.ordinal()]) {
         case 1:
            return var2 + 180.0F;
         case 2:
            return var2 + 90.0F;
         case 3:
            return var2 + 270.0F;
         default:
            return var2;
      }
   }

   public abstract int getWidthPixels();

   @Override
   public float getMirroredYaw(СЮ var1) {
      return this.getRotatedYaw(var1.toRotation(this.facingDirection));
   }

   @Override
   public void move(弟А var1, Ды var2) {
      if (!this.world.isRemote && !this.removed && var2.lengthSquared() > 0.0) {
         this.remove();
         this.onBroken((ЪЮ)null);
      }
   }

   @Override
   public 弟l getHorizontalFacing() {
      return this.facingDirection;
   }

   @Override
   public void tick() {
      if (!this.world.isRemote) {
         if (this.getPosY() < -64.0) {
            this.outOfWorld();
         }

         if (this.tickCounter1++ == 100) {
            this.tickCounter1 = 0;
            if (!this.removed && !this.onValidSurface()) {
               this.remove();
               this.onBroken((ЪЮ)null);
            }
         }
      }
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         if (!this.removed && !this.world.isRemote) {
            this.remove();
            this.markVelocityChanged();
            this.onBroken(var1.getTrueSource());
         }

         return true;
      }
   }

   @Override
   protected boolean shouldSetPosAfterLoading() {
      return false;
   }

   @Override
   public void addVelocity(double var1, double var3, double var5) {
      if (!this.world.isRemote && !this.removed && var1 * var1 + var3 * var3 + var5 * var5 > 0.0) {
         this.remove();
         this.onBroken((ЪЮ)null);
      }
   }
}
