package sg;

import java.util.Optional;

public class эл implements Iterable, йй {
   double minX;
   double minY;
   double minZ;
   double maxX;
   double maxY;
   double maxZ;

   public эл contract(double var1, double var3, double var5) {
      double var7 = this.minX;
      double var9 = this.minY;
      double var11 = this.minZ;
      double var13 = this.maxX;
      double var15 = this.maxY;
      double var17 = this.maxZ;
      if (var1 < 0.0) {
         var7 -= var1;
      } else if (var1 > 0.0) {
         var13 -= var1;
      }

      if (var3 < 0.0) {
         var9 -= var3;
      } else if (var3 > 0.0) {
         var15 -= var3;
      }

      if (var5 < 0.0) {
         var11 -= var5;
      } else if (var5 > 0.0) {
         var17 -= var5;
      }

      return new эл(var7, var9, var11, var13, var15, var17);
   }

   public static 弟l calcSideHit(эл var0, Ды var1, double[] var2, 弟l var3, double var4, double var6, double var8) {
      if (var4 > 1.0E-7) {
         var3 = checkSideForHit(var2, var3, var4, var6, var8, var0.minX, var0.minY, var0.maxY, var0.minZ, var0.maxZ, 弟l.WEST, var1.x, var1.y, var1.z);
      } else if (var4 < -1.0E-7) {
         var3 = checkSideForHit(var2, var3, var4, var6, var8, var0.maxX, var0.minY, var0.maxY, var0.minZ, var0.maxZ, 弟l.EAST, var1.x, var1.y, var1.z);
      }

      if (var6 > 1.0E-7) {
         var3 = checkSideForHit(var2, var3, var6, var8, var4, var0.minY, var0.minZ, var0.maxZ, var0.minX, var0.maxX, 弟l.DOWN, var1.y, var1.z, var1.x);
      } else if (var6 < -1.0E-7) {
         var3 = checkSideForHit(var2, var3, var6, var8, var4, var0.maxY, var0.minZ, var0.maxZ, var0.minX, var0.maxX, 弟l.UP, var1.y, var1.z, var1.x);
      }

      if (var8 > 1.0E-7) {
         var3 = checkSideForHit(var2, var3, var8, var4, var6, var0.minZ, var0.minX, var0.maxX, var0.minY, var0.maxY, 弟l.NORTH, var1.z, var1.x, var1.y);
      } else if (var8 < -1.0E-7) {
         var3 = checkSideForHit(var2, var3, var8, var4, var6, var0.maxZ, var0.minX, var0.maxX, var0.minY, var0.maxY, 弟l.SOUTH, var1.z, var1.x, var1.y);
      }

      return var3;
   }

   public double getYSize() {
      return this.maxY - this.minY;
   }

   public double getZSize() {
      return this.maxZ - this.minZ;
   }

   @Override
   public int hashCode() {
      long var1 = Double.doubleToLongBits(this.minX);
      int var3 = (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.minY);
      var3 = 31 * var3 + (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.minZ);
      var3 = 31 * var3 + (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.maxX);
      var3 = 31 * var3 + (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.maxY);
      var3 = 31 * var3 + (int)(var1 ^ var1 >>> 32);
      var1 = Double.doubleToLongBits(this.maxZ);
      return 31 * var3 + (int)(var1 ^ var1 >>> 32);
   }

   public эл(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.minX = Math.min(var1, var7);
      this.minY = Math.min(var3, var9);
      this.minZ = Math.min(var5, var11);
      this.maxX = Math.max(var1, var7);
      this.maxY = Math.max(var3, var9);
      this.maxZ = Math.max(var5, var11);
   }

   public эл offset(цМ var1) {
      return new эл(
         this.minX + (double)var1.getX(),
         this.minY + (double)var1.getY(),
         this.minZ + (double)var1.getZ(),
         this.maxX + (double)var1.getX(),
         this.maxY + (double)var1.getY(),
         this.maxZ + (double)var1.getZ()
      );
   }

   public double getMax(弟l$ы var1) {
      return var1.getCoordinate(this.maxX, this.maxY, this.maxZ);
   }

   public эл offset(double var1, double var3, double var5) {
      return new эл(this.minX + var1, this.minY + var3, this.minZ + var5, this.maxX + var1, this.maxY + var3, this.maxZ + var5);
   }

   public эл(цМ var1, цМ var2) {
      this((double)var1.getX(), (double)var1.getY(), (double)var1.getZ(), (double)var2.getX(), (double)var2.getY(), (double)var2.getZ());
   }

   @Override
   public String toString() {
      return "AABB[" + this.minX + ", " + this.minY + ", " + this.minZ + "] -> [" + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
   }

   public эл offset(Ды var1) {
      return this.offset(var1.x, var1.y, var1.z);
   }

   public эл(Ды var1, Ды var2) {
      this(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z);
   }

   public double getAverageEdgeLength() {
      double var1 = this.getXSize();
      double var3 = this.getYSize();
      double var5 = this.getZSize();
      return (var1 + var3 + var5) / 3.0;
   }

   public boolean intersects(Ды var1, Ды var2) {
      return this.intersects(
         Math.min(var1.x, var2.x),
         Math.min(var1.y, var2.y),
         Math.min(var1.z, var2.z),
         Math.max(var1.x, var2.x),
         Math.max(var1.y, var2.y),
         Math.max(var1.z, var2.z)
      );
   }

   public boolean contains(double var1, double var3, double var5) {
      return var1 >= this.minX && var1 < this.maxX && var3 >= this.minY && var3 < this.maxY && var5 >= this.minZ && var5 < this.maxZ;
   }

   public Optional rayTrace(Ды var1, Ды var2) {
      double[] var3 = new double[]{1.0};
      double var4 = var2.x - var1.x;
      double var6 = var2.y - var1.y;
      double var8 = var2.z - var1.z;
      弟l var10 = calcSideHit(this, var1, var3, (弟l)null, var4, var6, var8);
      if (var10 == null) {
         return Optional.empty();
      } else {
         double var11 = var3[0];
         return Optional.of(var1.add(var11 * var4, var11 * var6, var11 * var8));
      }
   }

   public эл intersect(эл var1) {
      double var2 = Math.max(this.minX, var1.minX);
      double var4 = Math.max(this.minY, var1.minY);
      double var6 = Math.max(this.minZ, var1.minZ);
      double var8 = Math.min(this.maxX, var1.maxX);
      double var10 = Math.min(this.maxY, var1.maxY);
      double var12 = Math.min(this.maxZ, var1.maxZ);
      return new эл(var2, var4, var6, var8, var10, var12);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof эл)) {
         return false;
      } else {
         эл var2 = (эл)var1;
         if (Double.compare(var2.minX, this.minX) != 0) {
            return false;
         } else if (Double.compare(var2.minY, this.minY) != 0) {
            return false;
         } else if (Double.compare(var2.minZ, this.minZ) != 0) {
            return false;
         } else if (Double.compare(var2.maxX, this.maxX) != 0) {
            return false;
         } else {
            return Double.compare(var2.maxY, this.maxY) != 0 ? false : Double.compare(var2.maxZ, this.maxZ) == 0;
         }
      }
   }

   public эл grow(double var1, double var3, double var5) {
      double var7 = this.minX - var1;
      double var9 = this.minY - var3;
      double var11 = this.minZ - var5;
      double var13 = this.maxX + var1;
      double var15 = this.maxY + var3;
      double var17 = this.maxZ + var5;
      return new эл(var7, var9, var11, var13, var15, var17);
   }

   public double getXSize() {
      return this.maxX - this.minX;
   }

   public эл(цМ var1) {
      this((double)var1.getX(), (double)var1.getY(), (double)var1.getZ(), (double)(var1.getX() + 1), (double)(var1.getY() + 1), (double)(var1.getZ() + 1));
   }

   public static 8衣 rayTrace(Iterable var0, Ды var1, Ды var2, цМ var3) {
      double[] var4 = new double[]{1.0};
      弟l var5 = null;
      double var6 = var2.x - var1.x;
      double var8 = var2.y - var1.y;
      double var10 = var2.z - var1.z;

      for (эл var13 : var0) {
         var5 = calcSideHit(var13.offset(var3), var1, var4, var5, var6, var8, var10);
      }

      if (var5 == null) {
         return null;
      } else {
         double var14 = var4[0];
         return new 8衣(var1.add(var14 * var6, var14 * var8, var14 * var10), var5, var3, false);
      }
   }

   public boolean intersects(эл var1) {
      return this.intersects(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ);
   }

   public эл grow(double var1) {
      return this.grow(var1, var1, var1);
   }

   public Ды getCenter() {
      return new Ды(УХ.lerp(0.5, this.minX, this.maxX), УХ.lerp(0.5, this.minY, this.maxY), УХ.lerp(0.5, this.minZ, this.maxZ));
   }

   public static эл toImmutable(сЮ var0) {
      return new эл((double)var0.minX, (double)var0.minY, (double)var0.minZ, (double)(var0.maxX + 1), (double)(var0.maxY + 1), (double)(var0.maxZ + 1));
   }

   public static эл fromVector(Ды var0) {
      return new эл(var0.x, var0.y, var0.z, var0.x + 1.0, var0.y + 1.0, var0.z + 1.0);
   }

   public эл union(эл var1) {
      double var2 = Math.min(this.minX, var1.minX);
      double var4 = Math.min(this.minY, var1.minY);
      double var6 = Math.min(this.minZ, var1.minZ);
      double var8 = Math.max(this.maxX, var1.maxX);
      double var10 = Math.max(this.maxY, var1.maxY);
      double var12 = Math.max(this.maxZ, var1.maxZ);
      return new эл(var2, var4, var6, var8, var10, var12);
   }

   public эл expand(double var1, double var3, double var5) {
      double var7 = this.minX;
      double var9 = this.minY;
      double var11 = this.minZ;
      double var13 = this.maxX;
      double var15 = this.maxY;
      double var17 = this.maxZ;
      if (var1 < 0.0) {
         var7 += var1;
      } else if (var1 > 0.0) {
         var13 += var1;
      }

      if (var3 < 0.0) {
         var9 += var3;
      } else if (var3 > 0.0) {
         var15 += var3;
      }

      if (var5 < 0.0) {
         var11 += var5;
      } else if (var5 > 0.0) {
         var17 += var5;
      }

      return new эл(var7, var9, var11, var13, var15, var17);
   }

   private static 弟l checkSideForHit(
      double[] var0,
      弟l var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      弟l var18,
      double var19,
      double var21,
      double var23
   ) {
      double var25 = (var8 - var19) / var2;
      double var27 = var21 + var25 * var4;
      double var29 = var23 + var25 * var6;
      if (0.0 < var25 && var25 < var0[0] && var10 - 1.0E-7 < var27 && var27 < var12 + 1.0E-7 && var14 - 1.0E-7 < var29 && var29 < var16 + 1.0E-7) {
         var0[0] = var25;
         return var18;
      } else {
         return var1;
      }
   }

   public boolean intersects(double var1, double var3, double var5, double var7, double var9, double var11) {
      return this.minX < var7 && this.maxX > var1 && this.minY < var9 && this.maxY > var3 && this.minZ < var11 && this.maxZ > var5;
   }

   public эл expand(Ды var1) {
      return this.expand(var1.x, var1.y, var1.z);
   }

   public эл shrink(double var1) {
      return this.grow(-var1);
   }

   public boolean contains(Ды var1) {
      return this.contains(var1.x, var1.y, var1.z);
   }

   public static эл withSizeAtOrigin(double var0, double var2, double var4) {
      return new эл(-var0 / 2.0, -var2 / 2.0, -var4 / 2.0, var0 / 2.0, var2 / 2.0, var4 / 2.0);
   }

   public double getMin(弟l$ы var1) {
      return var1.getCoordinate(this.minX, this.minY, this.minZ);
   }

   public boolean hasNaN() {
      return Double.isNaN(this.minX)
         || Double.isNaN(this.minY)
         || Double.isNaN(this.minZ)
         || Double.isNaN(this.maxX)
         || Double.isNaN(this.maxY)
         || Double.isNaN(this.maxZ);
   }
}
