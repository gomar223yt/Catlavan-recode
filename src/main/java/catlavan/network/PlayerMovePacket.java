package catlavan.network;

import catlavan.event.Event;

public class PlayerMovePacket extends Event implements Runnable {
   float yaw;
   double distance;
   boolean onGround;
   float pitch;
   boolean sprinting;

   public void setYaw(float var1) {
      this.yaw = var1;
   }

   public double getDistance() {
      return this.distance;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setPitch(float var1) {
      this.pitch = var1;
   }

   public void setOnGround(boolean var1) {
      this.onGround = var1;
   }

   public void setSprinting(boolean var1) {
      this.sprinting = var1;
   }

   public float getYaw() {
      return this.yaw;
   }

   public PlayerMovePacket(float var1, float var2, boolean var3, boolean var4, double var5) {
      this.yaw = var1;
      this.pitch = var2;
      this.sprinting = var3;
      this.onGround = var4;
      this.distance = var5;
   }

   public boolean isSprinting() {
      return this.sprinting;
   }
}
