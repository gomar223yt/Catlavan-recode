package sg;

import java.util.BitSet;

public final class с0 extends Ц4 {
   BitSet bitSet;
   int startX;
   int startY;
   int startZ;
   int endX;
   int endY;
   int endZ;
   int ySize;
   int zSize;
   int xSize;

   @Override
   public void setFilled(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.bitSet.set(this.getIndex(var1, var2, var3), var5);
      if (var4 && var5) {
         this.startX = Math.min(this.startX, var1);
         this.startY = Math.min(this.startY, var2);
         this.startZ = Math.min(this.startZ, var3);
         this.endX = Math.max(this.endX, var1 + 1);
         this.endY = Math.max(this.endY, var2 + 1);
         this.endZ = Math.max(this.endZ, var3 + 1);
      }
   }

   public с0(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      super(var1, var2, var3);
      this.bitSet = new BitSet(var1 * var2 * var3);
      this.startX = var4;
      this.startY = var5;
      this.startZ = var6;
      this.endX = var7;
      this.endY = var8;
      this.endZ = var9;
   }

   @Override
   public int getEnd(弟l$ы var1) {
      return var1.getCoordinate(this.endX, this.endY, this.endZ);
   }

   @Override
   public boolean isFilled(int var1, int var2, int var3) {
      return this.bitSet.get(this.getIndex(var1, var2, var3));
   }

   protected int getIndex(int var1, int var2, int var3) {
      return (var1 * this.ySize + var2) * this.zSize + var3;
   }

   static с0 func_197852_a(Ц4 var0, Ц4 var1, 3н var2, 3н var3, 3н var4, 弟3 var5) {
      с0 var6 = new с0(var2.func_212435_a().size() - 1, var3.func_212435_a().size() - 1, var4.func_212435_a().size() - 1);
      int[] var7 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      var2.forMergedIndexes((var7x, var8, var9) -> {
         boolean[] var10 = new boolean[]{false};
         boolean var11 = var3.forMergedIndexes((var10x, var11x, var12) -> {
            boolean[] var13 = new boolean[]{false};
            boolean var14 = var4.forMergedIndexes((var12x, var13x, var14x) -> {
               boolean var15 = var5.apply(var0.contains(var7x, var10x, var12x), var1.contains(var8, var11x, var13x));
               if (var15) {
                  var6.bitSet.set(var6.getIndex(var9, var12, var14x));
                  var7[2] = Math.min(var7[2], var14x);
                  var7[5] = Math.max(var7[5], var14x);
                  var13[0] = true;
               }

               return true;
            });
            if (var13[0]) {
               var7[1] = Math.min(var7[1], var12);
               var7[4] = Math.max(var7[4], var12);
               var10[0] = true;
            }

            return var14;
         });
         if (var10[0]) {
            var7[0] = Math.min(var7[0], var9);
            var7[3] = Math.max(var7[3], var9);
         }

         return var11;
      });
      var6.startX = var7[0];
      var6.startY = var7[1];
      var6.startZ = var7[2];
      var6.endX = var7[3] + 1;
      var6.endY = var7[4] + 1;
      var6.endZ = var7[5] + 1;
      return var6;
   }

   @Override
   protected boolean isZAxisLineFull(int var1, int var2, int var3, int var4) {
      if (var3 < 0 || var4 < 0 || var1 < 0) {
         return false;
      } else {
         return var3 < this.xSize && var4 < this.ySize && var2 <= this.zSize
            ? this.bitSet.nextClearBit(this.getIndex(var3, var4, var1)) >= this.getIndex(var3, var4, var2)
            : false;
      }
   }

   @Override
   public boolean isEmpty() {
      return this.bitSet.isEmpty();
   }

   @Override
   public int getStart(弟l$ы var1) {
      return var1.getCoordinate(this.startX, this.startY, this.startZ);
   }

   public с0(int var1, int var2, int var3) {
      this(var1, var2, var3, var1, var2, var3, 0, 0, 0);
   }

   public с0(Ц4 var1) {
      super(var1.xSize, var1.ySize, var1.zSize);
      if (var1 instanceof с0) {
         this.bitSet = (BitSet)((с0)var1).bitSet.clone();
      } else {
         this.bitSet = new BitSet(this.xSize * this.ySize * this.zSize);

         for (int var2 = 0; var2 < this.xSize; var2++) {
            for (int var3 = 0; var3 < this.ySize; var3++) {
               for (int var4 = 0; var4 < this.zSize; var4++) {
                  if (var1.isFilled(var2, var3, var4)) {
                     this.bitSet.set(this.getIndex(var2, var3, var4));
                  }
               }
            }
         }
      }

      this.startX = var1.getStart(弟l$ы.X);
      this.startY = var1.getStart(弟l$ы.Y);
      this.startZ = var1.getStart(弟l$ы.Z);
      this.endX = var1.getEnd(弟l$ы.X);
      this.endY = var1.getEnd(弟l$ы.Y);
      this.endZ = var1.getEnd(弟l$ы.Z);
   }

   @Override
   protected void setZAxisLine(int var1, int var2, int var3, int var4, boolean var5) {
      this.bitSet.set(this.getIndex(var3, var4, var1), this.getIndex(var3, var4, var2), var5);
   }
}
