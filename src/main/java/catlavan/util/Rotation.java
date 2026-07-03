package catlavan.util;

import sg.УХ;
import sg.ЪЮ;
import sg.衣х;
import sg.西ж;

public class Rotation implements McContextHolder {
   float pitch;
   float minPitch;
   float maxPitch;
   西ж mc;
   float yaw;

   public Rotation clamp() {
      this.pitch = УХ.clamp(this.pitch, minPitch, maxPitch);
      return this;
   }

   public float getPitch() {
      return this.pitch;
   }

   public static float getCameraPitch() {
      return mc.gameRenderer != null && mc.gameSettings != null
         ? (float)(mc.gameSettings.getPointOfView().func_243193_b() ? -1 : 1) * mc.gameRenderer.getActiveRenderInfo().getPitch()
         : 0.0F;
   }

   public Rotation interpolate(Rotation var1, float var2) {
      float var3 = lerpDegrees(this.yaw, var1.getYaw(), var2);
      float var4 = this.pitch + (var1.getPitch() - this.pitch) * var2;
      return new Rotation(var3, var4).clamp();
   }

   public double distanceTo(Rotation var1) {
      double var2 = (double)УХ.wrapDegrees(var1.getYaw() - this.yaw);
      double var4 = (double)(var1.getPitch() - this.pitch);
      return Math.hypot(var2, var4);
   }

   public static float getCameraYaw() {
      return mc.gameRenderer != null && mc.gameSettings != null
         ? УХ.wrapDegrees(mc.gameRenderer.getActiveRenderInfo().getYaw() + (float)(mc.gameSettings.getPointOfView().func_243193_b() ? 180 : 0))
         : 0.0F;
   }

   public Rotation(ЪЮ var1) {
      this.yaw = var1.rotationYaw;
      this.pitch = var1.rotationPitch;
   }

   @Override
   public String toString() {
      return "" + this.getYaw() + this.getPitch();
   }

   protected boolean canEqual(Object var1) {
      return var1 instanceof Rotation;
   }

   public void setPitch(float var1) {
      this.pitch = var1;
   }

   public 衣х toVec2f() {
      return new 衣х(this.yaw, this.pitch);
   }

   public void setYaw(float var1) {
      this.yaw = var1;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.getYaw());
      return var2 * 59 + Float.floatToIntBits(this.getPitch());
   }

   public Rotation() {
   }

   public float distanceToFloat(Rotation var1) {
      return (float)this.distanceTo(var1);
   }

   public static 衣х getCameraRotationVec2f() {
      return new 衣х(getCameraYaw(), getCameraPitch());
   }

   public Rotation(float var1, float var2) {
      this.yaw = var1;
      this.pitch = var2;
   }

   public float getYaw() {
      return this.yaw;
   }

   private static float lerpDegrees(float var0, float var1, float var2) {
      float var3 = УХ.wrapDegrees(var1 - var0);
      return УХ.wrapDegrees(var0 + var3 * var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Rotation)) {
         return false;
      } else {
         Rotation var2 = (Rotation)var1;
         if (!var2.canEqual(this)) {
            return false;
         } else {
            return Float.compare(this.getYaw(), var2.getYaw()) != 0 ? false : Float.compare(this.getPitch(), var2.getPitch()) == 0;
         }
      }
   }

   static {
      ОЪ = "Rotation(yaw=\u0001, pitch=\u0001)";
   }
}
