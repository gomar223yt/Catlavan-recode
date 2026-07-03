package sg;

import com.google.common.base.MoreObjects;
import sg.сЮ.西;

public class сЮ implements Runnable {
   int minX;
   int minY;
   int minZ;
   int maxX;
   int maxY;
   int maxZ;

   public сЮ(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.minX = var1;
      this.minY = var2;
      this.minZ = var3;
      this.maxX = var4;
      this.maxY = var5;
      this.maxZ = var6;
   }

   public static сЮ getNewBoundingBox() {
      return new сЮ(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this)
         .add("x0", this.minX)
         .add("y0", this.minY)
         .add("z0", this.minZ)
         .add("x1", this.maxX)
         .add("y1", this.maxY)
         .add("z1", this.maxZ)
         .toString();
   }

   public static сЮ func_236990_b_() {
      return new сЮ(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
   }

   public сЮ(int[] var1) {
      if (var1.length == 6) {
         this.minX = var1[0];
         this.minY = var1[1];
         this.minZ = var1[2];
         this.maxX = var1[3];
         this.maxY = var1[4];
         this.maxZ = var1[5];
      }
   }

   public int getXSize() {
      return this.maxX - this.minX + 1;
   }

   public void func_236989_a_(3й var1) {
      this.offset(var1.getX(), var1.getY(), var1.getZ());
   }

   public boolean intersectsWith(int var1, int var2, int var3, int var4) {
      return this.maxX >= var1 && this.minX <= var3 && this.maxZ >= var2 && this.minZ <= var4;
   }

   public static сЮ createProper(int var0, int var1, int var2, int var3, int var4, int var5) {
      return new сЮ(Math.min(var0, var3), Math.min(var1, var4), Math.min(var2, var5), Math.max(var0, var3), Math.max(var1, var4), Math.max(var2, var5));
   }

   public сЮ() {
   }

   public 3й func_215126_f() {
      return new цМ(this.minX + (this.maxX - this.minX + 1) / 2, this.minY + (this.maxY - this.minY + 1) / 2, this.minZ + (this.maxZ - this.minZ + 1) / 2);
   }

   public boolean intersectsWith(сЮ var1) {
      return this.maxX >= var1.minX
         && this.minX <= var1.maxX
         && this.maxZ >= var1.minZ
         && this.minZ <= var1.maxZ
         && this.maxY >= var1.minY
         && this.minY <= var1.maxY;
   }

   public сЮ func_215127_b(int var1, int var2, int var3) {
      return new сЮ(this.minX + var1, this.minY + var2, this.minZ + var3, this.maxX + var1, this.maxY + var2, this.maxZ + var3);
   }

   public boolean isVecInside(3й var1) {
      return var1.getX() >= this.minX
         && var1.getX() <= this.maxX
         && var1.getZ() >= this.minZ
         && var1.getZ() <= this.maxZ
         && var1.getY() >= this.minY
         && var1.getY() <= this.maxY;
   }

   public void offset(int var1, int var2, int var3) {
      this.minX += var1;
      this.minY += var2;
      this.minZ += var3;
      this.maxX += var1;
      this.maxY += var2;
      this.maxZ += var3;
   }

   public йь toNBTTagIntArray() {
      return new йь(new int[]{this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ});
   }

   public void expandTo(сЮ var1) {
      this.minX = Math.min(this.minX, var1.minX);
      this.minY = Math.min(this.minY, var1.minY);
      this.minZ = Math.min(this.minZ, var1.minZ);
      this.maxX = Math.max(this.maxX, var1.maxX);
      this.maxY = Math.max(this.maxY, var1.maxY);
      this.maxZ = Math.max(this.maxZ, var1.maxZ);
   }

   public int getYSize() {
      return this.maxY - this.minY + 1;
   }

   public 3й getLength() {
      return new 3й(this.maxX - this.minX, this.maxY - this.minY, this.maxZ - this.minZ);
   }

   public сЮ(сЮ var1) {
      this.minX = var1.minX;
      this.minY = var1.minY;
      this.minZ = var1.minZ;
      this.maxX = var1.maxX;
      this.maxY = var1.maxY;
      this.maxZ = var1.maxZ;
   }

   public сЮ(3й var1, 3й var2) {
      this.minX = Math.min(var1.getX(), var2.getX());
      this.minY = Math.min(var1.getY(), var2.getY());
      this.minZ = Math.min(var1.getZ(), var2.getZ());
      this.maxX = Math.max(var1.getX(), var2.getX());
      this.maxY = Math.max(var1.getY(), var2.getY());
      this.maxZ = Math.max(var1.getZ(), var2.getZ());
   }

   public сЮ(int var1, int var2, int var3, int var4) {
      this.minX = var1;
      this.minZ = var2;
      this.maxX = var3;
      this.maxZ = var4;
      this.minY = 1;
      this.maxY = 512;
   }

   public int getZSize() {
      return this.maxZ - this.minZ + 1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static сЮ getComponentToAddBoundingBox(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, 弟l var9) {
      switch (西.$SwitchMap$net$minecraft$util$Direction[var9.ordinal()]) {
         case 1:
            return new сЮ(var0 + var3, var1 + var4, var2 - var8 + 1 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var5);
         case 2:
            return new сЮ(var0 + var3, var1 + var4, var2 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var8 - 1 + var5);
         case 3:
            return new сЮ(var0 - var8 + 1 + var5, var1 + var4, var2 + var3, var0 + var5, var1 + var7 - 1 + var4, var2 + var6 - 1 + var3);
         case 4:
            return new сЮ(var0 + var5, var1 + var4, var2 + var3, var0 + var8 - 1 + var5, var1 + var7 - 1 + var4, var2 + var6 - 1 + var3);
         default:
            return new сЮ(var0 + var3, var1 + var4, var2 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var8 - 1 + var5);
      }
   }
}
