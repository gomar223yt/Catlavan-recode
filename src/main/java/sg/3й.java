package sg;

import com.google.common.base.MoreObjects;
import com.mojang.serialization.Codec;
import java.util.stream.IntStream;

public class 3й implements Comparable {
   int y;
   int z;
   int x;
   Codec CODEC;
   3й NULL_VECTOR;

   public boolean withinDistance(3й var1, double var2) {
      return this.distanceSq((double)var1.getX(), (double)var1.getY(), (double)var1.getZ(), false) < var2 * var2;
   }

   public 3й crossProduct(3й var1) {
      return new 3й(
         this.getY() * var1.getZ() - this.getZ() * var1.getY(),
         this.getZ() * var1.getX() - this.getX() * var1.getZ(),
         this.getX() * var1.getY() - this.getY() * var1.getX()
      );
   }

   public int manhattanDistance(3й var1) {
      float var2 = (float)Math.abs(var1.getX() - this.getX());
      float var3 = (float)Math.abs(var1.getY() - this.getY());
      float var4 = (float)Math.abs(var1.getZ() - this.getZ());
      return (int)(var2 + var3 + var4);
   }

   protected void setY(int var1) {
      this.y = var1;
   }

   public int getY() {
      return this.y;
   }

   public 3й up() {
      return this.up(1);
   }

   public int getZ() {
      return this.z;
   }

   protected void setX(int var1) {
      this.x = var1;
   }

   public static void Щя() {
      CODEC = Codec.INT_STREAM
         .comapFlatMap(
            var0 -> 诶У.validateIntStreamSize(var0, 3).map(var0x -> new 3й(var0x[0], var0x[1], var0x[2])),
            var0 -> IntStream.of(var0.getX(), var0.getY(), var0.getZ())
         );
      NULL_VECTOR = new 3й(0, 0, 0);
   }

   public boolean withinDistance(зВ var1, double var2) {
      return this.distanceSq(var1.getX(), var1.getY(), var1.getZ(), true) < var2 * var2;
   }

   public double distanceSq(double var1, double var3, double var5, boolean var7) {
      double var8 = var7 ? 0.5 : 0.0;
      double var10 = (double)this.getX() + var8 - var1;
      double var12 = (double)this.getY() + var8 - var3;
      double var14 = (double)this.getZ() + var8 - var5;
      return var10 * var10 + var12 * var12 + var14 * var14;
   }

   public 3й down() {
      return this.down(1);
   }

   public 3й down(int var1) {
      return this.offset(弟l.DOWN, var1);
   }

   public _й/* $VF was: 3й*/(double var1, double var3, double var5) {
      this(УХ.floor(var1), УХ.floor(var3), УХ.floor(var5));
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this).add("x", this.getX()).add("y", this.getY()).add("z", this.getZ()).toString();
   }

   public 3й offset(弟l var1, int var2) {
      return var2 == 0 ? this : new 3й(this.getX() + var1.getXOffset() * var2, this.getY() + var1.getYOffset() * var2, this.getZ() + var1.getZOffset() * var2);
   }

   protected void setZ(int var1) {
      this.z = var1;
   }

   public double distanceSq(3й var1) {
      return this.distanceSq((double)var1.getX(), (double)var1.getY(), (double)var1.getZ(), true);
   }

   public 3й up(int var1) {
      return this.offset(弟l.UP, var1);
   }

   public String getCoordinatesAsString() {
      return this.getX() + ", " + this.getY() + ", " + this.getZ();
   }

   public _й/* $VF was: 3й*/(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   @Override
   public int hashCode() {
      return (this.getY() + this.getZ() * 31) * 31 + this.getX();
   }

   public int func_243648_a(弟l$ы var1) {
      return var1.getCoordinate(this.x, this.y, this.z);
   }

   public int getX() {
      return this.x;
   }

   public double distanceSq(зВ var1, boolean var2) {
      return this.distanceSq(var1.getX(), var1.getY(), var1.getZ(), var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof 3й)) {
         return false;
      } else {
         3й var2 = (3й)var1;
         if (this.getX() != var2.getX()) {
            return false;
         } else {
            return this.getY() != var2.getY() ? false : this.getZ() == var2.getZ();
         }
      }
   }

   public int compareTo(3й var1) {
      if (this.getY() == var1.getY()) {
         return this.getZ() == var1.getZ() ? this.getX() - var1.getX() : this.getZ() - var1.getZ();
      } else {
         return this.getY() - var1.getY();
      }
   }
}
