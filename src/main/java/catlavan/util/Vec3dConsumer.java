package catlavan.util;

import catlavan.event.Event;

public class Vec3dConsumer extends Event {
   public double getY() {
      return this.6;
   }

   public double getX() {
      return this.5;
   }

   public double getZ() {
      return this.Я;
   }

   public Vec3dConsumer(double var1, double var3, double var5) {
      this.5 = var1;
      this.6 = var3;
      this.Я = var5;
   }
}
