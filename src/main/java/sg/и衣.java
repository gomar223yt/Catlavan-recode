package sg;

import java.util.function.Consumer;

public class и衣 implements Consumer {
   int startX;
   int startY;
   int startZ;
   int xWidth;
   int yHeight;
   int zWidth;
   int totalAmount;
   int x;
   int y;
   int z;
   int currentAmount;

   public и衣(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.startX = var1;
      this.startY = var2;
      this.startZ = var3;
      this.xWidth = var4 - var1 + 1;
      this.yHeight = var5 - var2 + 1;
      this.zWidth = var6 - var3 + 1;
      this.totalAmount = this.xWidth * this.yHeight * this.zWidth;
   }

   public int numBoundariesTouched() {
      int var1 = 0;
      if (this.x == 0 || this.x == this.xWidth - 1) {
         var1++;
      }

      if (this.y == 0 || this.y == this.yHeight - 1) {
         var1++;
      }

      if (this.z == 0 || this.z == this.zWidth - 1) {
         var1++;
      }

      return var1;
   }

   public boolean hasNext() {
      if (this.currentAmount == this.totalAmount) {
         return false;
      } else {
         this.x = this.currentAmount % this.xWidth;
         int var1 = this.currentAmount / this.xWidth;
         this.y = var1 % this.yHeight;
         this.z = var1 / this.yHeight;
         this.currentAmount++;
         return true;
      }
   }

   public int getY() {
      return this.startY + this.y;
   }

   public int getZ() {
      return this.startZ + this.z;
   }

   public int getX() {
      return this.startX + this.x;
   }
}
