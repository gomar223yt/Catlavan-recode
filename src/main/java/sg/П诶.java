package sg;

import catlavan.event.EventBus;
import catlavan.module.render.AntiEffectsModule;
import catlavan.util.AnimationUtil;
import catlavan.util.BiConsumerImpl;
import catlavan.util.Reflector;
import catlavan.util.Vec3f;
import java.lang.constant.Constable;

public class П诶 implements Constable, Comparable {
   Ды pos = Ды.ZERO;
   цМ$Л blockPos = new цМ$Л();
   0с look = new 0с(0.0F, 0.0F, 1.0F);
   0с up = new 0с(0.0F, 1.0F, 0.0F);
   0с left = new 0с(1.0F, 0.0F, 0.0F);
   ъO rotation = new ъO(0.0F, 0.0F, 0.0F, 1.0F);
   boolean thirdPerson;
   boolean valid;
   O0 world;
   ЪЮ renderViewEntity;
   boolean thirdPersonReverse;
   float previousHeight;
   float height;
   float yaw;
   float pitch;
   float interpolatedDistance;

   public boolean isThirdPerson() {
      return this.thirdPerson;
   }

   public void update(O0 var1, ЪЮ var2, boolean var3, boolean var4, float var5) {
      this.valid = true;
      this.world = var1;
      this.renderViewEntity = var2;
      this.thirdPerson = var3;
      this.thirdPersonReverse = var4;
      float var6 = var2.getYaw(var5);
      float var7 = var2.getPitch(var5);
      if (var2 instanceof п7) {
         Vec3f var8 = new Vec3f(var6, var7, var5);
         EventBus.post(var8);
         var6 = var8.getX();
         var7 = var8.getY();
      }

      this.setDirection(var6, var7);
      this.setPosition(
         УХ.lerp((double)var5, var2.prevPosX, var2.getPosX()),
         УХ.lerp((double)var5, var2.prevPosY, var2.getPosY()) + (double)УХ.lerp(var5, this.previousHeight, this.height),
         УХ.lerp((double)var5, var2.prevPosZ, var2.getPosZ())
      );
      if (var3) {
         if (var4) {
            this.setDirection(this.yaw + 180.0F, -this.pitch);
         }

         this.movePosition(-this.calcCameraDistance(4.0), 0.0, 0.0);
      } else if (var2 instanceof ск && ((ск)var2).isSleeping()) {
         弟l var9 = ((ск)var2).getBedDirection();
         this.setDirection(var9 != null ? var9.getHorizontalAngle() - 180.0F : 0.0F, 0.0F);
         this.movePosition(0.0, 0.3, 0.0);
      }
   }

   public Ды getProjectedView() {
      return this.pos;
   }

   public float getPitch() {
      return this.pitch;
   }

   public boolean isValid() {
      return this.valid;
   }

   public ъO getRotation() {
      return this.rotation;
   }

   public Сй getFluidState() {
      if (!this.valid) {
         return яЙ.EMPTY.getDefaultState();
      } else {
         Сй var1 = this.world.getFluidState(this.blockPos);
         return !var1.isEmpty() && this.pos.y >= (double)((float)this.blockPos.getY() + var1.getActualHeight(this.world, this.blockPos))
            ? яЙ.EMPTY.getDefaultState()
            : var1;
      }
   }

   public float getYaw() {
      return this.yaw;
   }

   public цМ getBlockPos() {
      return this.blockPos;
   }

   protected void movePosition(double var1, double var3, double var5) {
      double var7 = (double)this.look.getX() * var1 + (double)this.up.getX() * var3 + (double)this.left.getX() * var5;
      double var9 = (double)this.look.getY() * var1 + (double)this.up.getY() * var3 + (double)this.left.getY() * var5;
      double var11 = (double)this.look.getZ() * var1 + (double)this.up.getZ() * var3 + (double)this.left.getZ() * var5;
      this.setPosition(new Ды(this.pos.x + var7, this.pos.y + var9, this.pos.z + var11));
   }

   public void setAnglesInternal(float var1, float var2) {
      this.yaw = var1;
      this.pitch = var2;
   }

   protected void setDirection(float var1, float var2) {
      this.pitch = var2;
      this.yaw = var1;
      this.rotation.set(0.0F, 0.0F, 0.0F, 1.0F);
      this.rotation.multiply(0с.YP.rotationDegrees(-var1));
      this.rotation.multiply(0с.XP.rotationDegrees(var2));
      this.look.set(0.0F, 0.0F, 1.0F);
      this.look.transform(this.rotation);
      this.up.set(0.0F, 1.0F, 0.0F);
      this.up.transform(this.rotation);
      this.left.set(1.0F, 0.0F, 0.0F);
      this.left.transform(this.rotation);
   }

   public final 0с getViewVector() {
      return this.look;
   }

   public ЪЮ getRenderViewEntity() {
      return this.renderViewEntity;
   }

   public йщ getBlockAtCamera() {
      if (!this.valid) {
         return Рщ.AIR.getDefaultState();
      } else {
         йщ var1 = this.world.getBlockState(this.blockPos);
         if (Reflector.iForgeBlockStateGetLightValue.3ч()) {
            var1 = (йщ)Reflector.invokeObject(var1, Reflector.iForgeBlockStateGetLightValue, this.world, this.blockPos, this.pos);
         }

         return var1;
      }
   }

   public йщ getBlockState() {
      return !this.valid ? Рщ.AIR.getDefaultState() : this.world.getBlockState(this.blockPos);
   }

   protected void setPosition(Ды var1) {
      this.pos = var1;
      this.blockPos.setPos(var1.x, var1.y, var1.z);
   }

   public void interpolateHeight() {
      if (this.renderViewEntity != null) {
         this.previousHeight = this.height;
         this.height = this.height + (this.renderViewEntity.getEyeHeight() - this.height) * 0.5F;
      }
   }

   public void clear() {
      this.world = null;
      this.renderViewEntity = null;
      this.valid = false;
   }

   protected void setPosition(double var1, double var3, double var5) {
      this.setPosition(new Ды(var1, var3, var5));
   }

   public final 0с getUpVector() {
      return this.up;
   }

   private double calcCameraDistance(double var1) {
      AntiEffectsModule var3 = BiConsumerImpl.й.module62;
      if (!AntiEffectsModule.boolSettingsGroup.isCheckedByIndex(0) || !var3.isEnabled()) {
         for (int var4 = 0; var4 < 8; var4++) {
            float var5 = (float)((var4 & 1) * 2 - 1);
            float var6 = (float)((var4 >> 1 & 1) * 2 - 1);
            float var7 = (float)((var4 >> 2 & 1) * 2 - 1);
            var5 *= 0.1F;
            var6 *= 0.1F;
            var7 *= 0.1F;
            Ды var8 = this.pos.add((double)var5, (double)var6, (double)var7);
            Ды var9 = new Ды(
               this.pos.x - (double)this.look.getX() * var1 + (double)var5 + (double)var7,
               this.pos.y - (double)this.look.getY() * var1 + (double)var6,
               this.pos.z - (double)this.look.getZ() * var1 + (double)var7
            );
            8衣 var10 = this.world.rayTraceBlocks(new жФ(var8, var9, Тк.VISUAL, Л.NONE, this.renderViewEntity));
            if (var10.getType() != ч7.MISS) {
               double var11 = var10.getHitVec().distanceTo(this.pos);
               if (var11 < var1) {
                  var1 = var11;
               }
            }
         }
      }

      this.interpolatedDistance = AnimationUtil.lerpFloat(this.interpolatedDistance, (float)var1, 10.0F);
      return (double)this.interpolatedDistance;
   }
}
