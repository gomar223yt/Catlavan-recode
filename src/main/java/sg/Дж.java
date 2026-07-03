package sg;

import java.lang.constant.Constable;

public final class Дж extends Ц4 implements Constable, Comparable {
   Ц4 part;
   int startX;
   int startY;
   int startZ;
   int endX;
   int endY;
   int endZ;

   @Override
   public int getStart(弟l$ы var1) {
      return Math.max(0, this.part.getStart(var1) - var1.getCoordinate(this.startX, this.startY, this.startZ));
   }

   @Override
   public boolean isFilled(int var1, int var2, int var3) {
      return this.part.isFilled(this.startX + var1, this.startY + var2, this.startZ + var3);
   }

   protected Дж(Ц4 var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      super(var5 - var2, var6 - var3, var7 - var4);
      this.part = var1;
      this.startX = var2;
      this.startY = var3;
      this.startZ = var4;
      this.endX = var5;
      this.endY = var6;
      this.endZ = var7;
   }

   @Override
   public int getEnd(弟l$ы var1) {
      return Math.min(var1.getCoordinate(this.endX, this.endY, this.endZ), this.part.getEnd(var1) - var1.getCoordinate(this.startX, this.startY, this.startZ));
   }

   @Override
   public void setFilled(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.part.setFilled(this.startX + var1, this.startY + var2, this.startZ + var3, var4, var5);
   }
}
