package sg;

import java.util.EnumSet;

public class Ды implements зВ {
   double z;
   double x;
   double y;
   static Ды ZERO;

   public static Ды copyCenteredHorizontally(3й var0) {
      return new Ды((double)var0.getX() + 0.5, (double)var0.getY(), (double)var0.getZ() + 0.5);
   }

   @Override
   public final double getZ() {
      return this.z;
   }

   public double squareDistanceTo(double var1, double var3, double var5) {
      double var7 = var1 - this.x;
      double var9 = var3 - this.y;
      double var11 = var5 - this.z;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Ды)) {
         return false;
      } else {
         Ды var2 = (Ды)var1;
         if (Double.compare(var2.x, this.x) != 0) {
            return false;
         } else {
            return Double.compare(var2.y, this.y) != 0 ? false : Double.compare(var2.z, this.z) == 0;
         }
      }
   }

   @Override
   public int hashCode() {
      long var1 = Double.doubleToLongBits(this.x);
      int var3 = (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.y);
      var3 = 31 * var3 + (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.z);
      return 31 * var3 + (int)(var1 ^ var1 >>> 32);
   }

   public Ды subtractReverse(Ды var1) {
      return new Ды(var1.x - this.x, var1.y - this.y, var1.z - this.z);
   }

   public double distanceTo(Ды var1) {
      double var2 = var1.x - this.x;
      double var4 = var1.y - this.y;
      double var6 = var1.z - this.z;
      return (double)УХ.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public Ды lerp(Ды var1, double var2) {
      return new Ды(УХ.lerp(var2, this.x, var1.x), УХ.lerp(var2, this.y, var1.y), УХ.lerp(var2, this.z, var1.z));
   }

   public static Ды fromPitchYaw(衣х var0) {
      return fromPitchYaw(var0.x, var0.y);
   }

   public Ды rotateRoll(float var1) {
      float var2 = УХ.cos(var1);
      float var3 = УХ.sin(var1);
      double var4 = this.x * (double)var2 + this.y * (double)var3;
      double var6 = this.y * (double)var2 - this.x * (double)var3;
      double var8 = this.z;
      return new Ды(var4, var6, var8);
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ")";
   }

   public Ды mul(Ды var1) {
      return this.mul(var1.x, var1.y, var1.z);
   }

   public Ды align(EnumSet var1) {
      double var2 = var1.contains(弟l$ы.X) ? (double)УХ.floor(this.x) : this.x;
      double var4 = var1.contains(弟l$ы.Y) ? (double)УХ.floor(this.y) : this.y;
      double var6 = var1.contains(弟l$ы.Z) ? (double)УХ.floor(this.z) : this.z;
      return new Ды(var2, var4, var6);
   }

   public double lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public double getCoordinate(弟l$ы var1) {
      return var1.getCoordinate(this.x, this.y, this.z);
   }

   public double length() {
      return (double)УХ.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public Ды add(Ды var1) {
      return this.add(var1.x, var1.y, var1.z);
   }

   public Ды mul(double var1, double var3, double var5) {
      return new Ды(this.x * var1, this.y * var3, this.z * var5);
   }

   @Override
   public final double getY() {
      return this.y;
   }

   public Ды subtract(Ды var1) {
      return this.subtract(var1.x, var1.y, var1.z);
   }

   public static Ды copyCenteredWithVerticalOffset(3й var0, double var1) {
      return new Ды((double)var0.getX() + 0.5, (double)var0.getY() + var1, (double)var0.getZ() + 0.5);
   }

   public Ды scale(double var1) {
      return this.mul(var1, var1, var1);
   }

   public static Ды copy(3й var0) {
      return new Ды((double)var0.getX(), (double)var0.getY(), (double)var0.getZ());
   }

   public boolean isWithinDistanceOf(зВ var1, double var2) {
      return this.squareDistanceTo(var1.getX(), var1.getY(), var1.getZ()) < var2 * var2;
   }

   public Ды rotatePitch(float var1) {
      float var2 = УХ.cos(var1);
      float var3 = УХ.sin(var1);
      double var4 = this.x;
      double var6 = this.y * (double)var2 + this.z * (double)var3;
      double var8 = this.z * (double)var2 - this.y * (double)var3;
      return new Ды(var4, var6, var8);
   }

   public Ды normalize() {
      double var1 = (double)УХ.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      return var1 < 1.0E-4 ? ZERO : new Ды(this.x / var1, this.y / var1, this.z / var1);
   }

   public Ды(0с var1) {
      this((double)var1.getX(), (double)var1.getY(), (double)var1.getZ());
   }

   public static Ды fromPitchYaw(float var0, float var1) {
      float var2 = УХ.cos(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var3 = УХ.sin(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = -УХ.cos(-var0 * (float) (Math.PI / 180.0));
      float var5 = УХ.sin(-var0 * (float) (Math.PI / 180.0));
      return new Ды((double)(var3 * var4), (double)var5, (double)(var2 * var4));
   }

   public double dotProduct(Ды var1) {
      return this.x * var1.x + this.y * var1.y + this.z * var1.z;
   }

   public Ды add(double var1, double var3, double var5) {
      return new Ды(this.x + var1, this.y + var3, this.z + var5);
   }

   public Ды rotateYaw(float var1) {
      float var2 = УХ.cos(var1);
      float var3 = УХ.sin(var1);
      double var4 = this.x * (double)var2 + this.z * (double)var3;
      double var6 = this.y;
      double var8 = this.z * (double)var2 - this.x * (double)var3;
      return new Ды(var4, var6, var8);
   }

   public static Ды unpack(int var0) {
      double var1 = (double)(var0 >> 16 & 0xFF) / 255.0;
      double var3 = (double)(var0 >> 8 & 0xFF) / 255.0;
      double var5 = (double)(var0 & 0xFF) / 255.0;
      return new Ды(var1, var3, var5);
   }

   public Ды crossProduct(Ды var1) {
      return new Ды(this.y * var1.z - this.z * var1.y, this.z * var1.x - this.x * var1.z, this.x * var1.y - this.y * var1.x);
   }

   public static void рЮ() {
      ZERO = new Ды(0.0, 0.0, 0.0);
   }

   public double squareDistanceTo(Ды var1) {
      double var2 = var1.x - this.x;
      double var4 = var1.y - this.y;
      double var6 = var1.z - this.z;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   @Override
   public final double getX() {
      return this.x;
   }

   public Ды subtract(double var1, double var3, double var5) {
      return this.add(-var1, -var3, -var5);
   }

   public Ды(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }

   public Ды inverse() {
      return this.scale(-1.0);
   }

   public static double lerp(double var0, double var2, double var4) {
      return var0 + var4 * (var2 - var0);
   }

   public static Ды copyCentered(3й var0) {
      return new Ды((double)var0.getX() + 0.5, (double)var0.getY() + 0.5, (double)var0.getZ() + 0.5);
   }
}
