package catlavan.util;

import catlavan.event.Event;

public class Vec3f extends Event implements McContextHolder {
   float x;
   float y;
   float z;

   public Vec3f(float var1, float var2, float var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public float getZ() {
      return this.z;
   }

   public void setZ(float var1) {
      this.z = var1;
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public void setX(float var1) {
      this.x = var1;
   }

   public void setY(float var1) {
      this.y = var1;
   }
}
