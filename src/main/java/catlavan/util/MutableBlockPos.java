package catlavan.util;

import sg.УХ;
import sg.цМ;
import sg.弟l;

public class MutableBlockPos extends цМ implements Comparable {
   int x;
   MutableBlockPos[] neighbors;
   int y;
   int z;
   boolean dirty;
   int cacheDepth;

   @Override
   public int getX() {
      return this.x;
   }

   public MutableBlockPos(double var1, double var3, double var5) {
      this(УХ.floor(var1), УХ.floor(var3), УХ.floor(var5));
   }

   public static Iterable getAllInBoxMutable(цМ var0, цМ var1) {
      цМ var2 = new цМ(Math.min(var0.getX(), var1.getX()), Math.min(var0.getY(), var1.getY()), Math.min(var0.getZ(), var1.getZ()));
      цМ var3 = new цМ(Math.max(var0.getX(), var1.getX()), Math.max(var0.getY(), var1.getY()), Math.max(var0.getZ(), var1.getZ()));
      return new NodeRange(var2, var3);
   }

   @Override
   public цМ offset(弟l var1, int var2) {
      return var2 == 1 ? this.offset(var1) : super.offset(var1, var2).toImmutable();
   }

   public void setFromDoubles(double var1, double var3, double var5) {
      this.method1687(УХ.floor(var1), УХ.floor(var3), УХ.floor(var5));
   }

   private void updateNeighbors() {
      for (int var1 = 0; var1 < 6; var1++) {
         MutableBlockPos var2 = this.neighbors[var1];
         if (var2 != null) {
            弟l var3 = 弟l.VALUES[var1];
            int var4 = this.x + var3.getXOffset();
            int var5 = this.y + var3.getYOffset();
            int var6 = this.z + var3.getZOffset();
            var2.method1687(var4, var5, var6);
         }
      }

      this.dirty = false;
   }

   public void setOffset(цМ var1, 弟l var2) {
      this.x = var1.getX() + var2.getXOffset();
      this.y = var1.getY() + var2.getYOffset();
      this.z = var1.getZ() + var2.getZOffset();
   }

   @Override
   public int getY() {
      return this.y;
   }

   @Override
   public int getZ() {
      return this.z;
   }

   public MutableBlockPos(int var1, int var2, int var3) {
      this(var1, var2, var3, 0);
   }

   public void setDoubleOffset(цМ var1, 弟l var2, 弟l var3) {
      this.x = var1.getX() + var2.getXOffset() + var3.getXOffset();
      this.y = var1.getY() + var2.getYOffset() + var3.getYOffset();
      this.z = var1.getZ() + var2.getZOffset() + var3.getZOffset();
   }

   @Override
   public цМ offset(弟l var1) {
      if (this.cacheDepth <= 0) {
         return super.offset(var1, 1).toImmutable();
      } else {
         if (this.neighbors == null) {
            this.neighbors = new MutableBlockPos[弟l.VALUES.length];
         }

         if (this.dirty) {
            this.updateNeighbors();
         }

         int var2 = var1.getIndex();
         MutableBlockPos var3 = this.neighbors[var2];
         if (var3 == null) {
            int var4 = this.x + var1.getXOffset();
            int var5 = this.y + var1.getYOffset();
            int var6 = this.z + var1.getZOffset();
            var3 = new MutableBlockPos(var4, var5, var6, this.cacheDepth - 1);
            this.neighbors[var2] = var3;
         }

         return var3;
      }
   }

   public MutableBlockPos() {
      this(0, 0, 0, 0);
   }

   public MutableBlockPos(int var1, int var2, int var3, int var4) {
      super(0, 0, 0);
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.cacheDepth = var4;
   }

   @Override
   public цМ toImmutable() {
      return new цМ(this.x, this.y, this.z);
   }

   public void method1687(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.dirty = true;
   }
}
