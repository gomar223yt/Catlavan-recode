package sg;

import java.util.function.Supplier;

public abstract class Ц4 implements Supplier {
   int xSize;
   int ySize;
   int zSize;
   static 弟l$ы[] AXIS_VALUES;

   public abstract boolean isFilled(int var1, int var2, int var3);

   public int getXSize() {
      return this.getSize(弟l$ы.X);
   }

   public int getSize(弟l$ы var1) {
      return var1.getCoordinate(this.xSize, this.ySize, this.zSize);
   }

   protected Ц4(int var1, int var2, int var3) {
      this.xSize = var1;
      this.ySize = var2;
      this.zSize = var3;
   }

   public boolean isEmpty() {
      for (弟l$ы var4 : AXIS_VALUES) {
         if (this.getStart(var4) >= this.getEnd(var4)) {
            return true;
         }
      }

      return false;
   }

   public abstract void setFilled(int var1, int var2, int var3, boolean var4, boolean var5);

   public abstract int getStart(弟l$ы var1);

   public boolean containsWithRotation(Цу var1, int var2, int var3, int var4) {
      return this.contains(
         var1.getCoordinate(var2, var3, var4, 弟l$ы.X), var1.getCoordinate(var2, var3, var4, 弟l$ы.Y), var1.getCoordinate(var2, var3, var4, 弟l$ы.Z)
      );
   }

   public abstract int getEnd(弟l$ы var1);

   protected void setZAxisLine(int var1, int var2, int var3, int var4, boolean var5) {
      for (int var6 = var1; var6 < var2; var6++) {
         this.setFilled(var3, var4, var6, false, var5);
      }
   }

   private void forEachEdgeOnAxis(Ц4$ф var1, Цу var2, boolean var3) {
      Цу var4 = var2.reverse();
      int var5 = this.getSize(var4.rotate(弟l$ы.X));
      int var6 = this.getSize(var4.rotate(弟l$ы.Y));
      int var7 = this.getSize(var4.rotate(弟l$ы.Z));

      for (int var8 = 0; var8 <= var5; var8++) {
         for (int var9 = 0; var9 <= var6; var9++) {
            int var10 = -1;

            for (int var11 = 0; var11 <= var7; var11++) {
               int var12 = 0;
               int var13 = 0;

               for (int var14 = 0; var14 <= 1; var14++) {
                  for (int var15 = 0; var15 <= 1; var15++) {
                     if (this.containsWithRotation(var4, var8 + var14 - 1, var9 + var15 - 1, var11)) {
                        var12++;
                        var13 ^= var14 ^ var15;
                     }
                  }
               }

               if (var12 == 1 || var12 == 3 || var12 == 2 && (var13 & 1) == 0) {
                  if (var3) {
                     if (var10 == -1) {
                        var10 = var11;
                     }
                  } else {
                     var1.consume(
                        var4.getCoordinate(var8, var9, var11, 弟l$ы.X),
                        var4.getCoordinate(var8, var9, var11, 弟l$ы.Y),
                        var4.getCoordinate(var8, var9, var11, 弟l$ы.Z),
                        var4.getCoordinate(var8, var9, var11 + 1, 弟l$ы.X),
                        var4.getCoordinate(var8, var9, var11 + 1, 弟l$ы.Y),
                        var4.getCoordinate(var8, var9, var11 + 1, 弟l$ы.Z)
                     );
                  }
               } else if (var10 != -1) {
                  var1.consume(
                     var4.getCoordinate(var8, var9, var10, 弟l$ы.X),
                     var4.getCoordinate(var8, var9, var10, 弟l$ы.Y),
                     var4.getCoordinate(var8, var9, var10, 弟l$ы.Z),
                     var4.getCoordinate(var8, var9, var11, 弟l$ы.X),
                     var4.getCoordinate(var8, var9, var11, 弟l$ы.Y),
                     var4.getCoordinate(var8, var9, var11, 弟l$ы.Z)
                  );
                  var10 = -1;
               }
            }
         }
      }
   }

   public void forEachBox(Ц4$ф var1, boolean var2) {
      с0 var3 = new с0(this);

      for (int var4 = 0; var4 <= this.xSize; var4++) {
         for (int var5 = 0; var5 <= this.ySize; var5++) {
            int var6 = -1;

            for (int var7 = 0; var7 <= this.zSize; var7++) {
               if (var3.contains(var4, var5, var7)) {
                  if (var2) {
                     if (var6 == -1) {
                        var6 = var7;
                     }
                  } else {
                     var1.consume(var4, var5, var7, var4 + 1, var5 + 1, var7 + 1);
                  }
               } else if (var6 != -1) {
                  int var8 = var4;
                  int var9 = var4;
                  int var10 = var5;
                  int var11 = var5;
                  var3.setZAxisLine(var6, var7, var4, var5, false);

                  while (var3.isZAxisLineFull(var6, var7, var8 - 1, var10)) {
                     var3.setZAxisLine(var6, var7, var8 - 1, var10, false);
                     var8--;
                  }

                  while (var3.isZAxisLineFull(var6, var7, var9 + 1, var10)) {
                     var3.setZAxisLine(var6, var7, var9 + 1, var10, false);
                     var9++;
                  }

                  while (var3.isXZRectangleFull(var8, var9 + 1, var6, var7, var10 - 1)) {
                     for (int var12 = var8; var12 <= var9; var12++) {
                        var3.setZAxisLine(var6, var7, var12, var10 - 1, false);
                     }

                     var10--;
                  }

                  while (var3.isXZRectangleFull(var8, var9 + 1, var6, var7, var11 + 1)) {
                     for (int var13 = var8; var13 <= var9; var13++) {
                        var3.setZAxisLine(var6, var7, var13, var11 + 1, false);
                     }

                     var11++;
                  }

                  var1.consume(var8, var10, var6, var9 + 1, var11 + 1, var7);
                  var6 = -1;
               }
            }
         }
      }
   }

   public int getYSize() {
      return this.getSize(弟l$ы.Y);
   }

   public int getZSize() {
      return this.getSize(弟l$ы.Z);
   }

   public void forEachFace(Ц4$西 var1) {
      this.forEachFaceOnAxis(var1, Цу.NONE);
      this.forEachFaceOnAxis(var1, Цу.FORWARD);
      this.forEachFaceOnAxis(var1, Цу.BACKWARD);
   }

   protected boolean isZAxisLineFull(int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var2; var5++) {
         if (!this.contains(var3, var4, var5)) {
            return false;
         }
      }

      return true;
   }

   private void forEachFaceOnAxis(Ц4$西 var1, Цу var2) {
      Цу var3 = var2.reverse();
      弟l$ы var4 = var3.rotate(弟l$ы.Z);
      int var5 = this.getSize(var3.rotate(弟l$ы.X));
      int var6 = this.getSize(var3.rotate(弟l$ы.Y));
      int var7 = this.getSize(var4);
      弟l var8 = 弟l.getFacingFromAxisDirection(var4, 弟l$ж.NEGATIVE);
      弟l var9 = 弟l.getFacingFromAxisDirection(var4, 弟l$ж.POSITIVE);

      for (int var10 = 0; var10 < var5; var10++) {
         for (int var11 = 0; var11 < var6; var11++) {
            boolean var12 = false;

            for (int var13 = 0; var13 <= var7; var13++) {
               boolean var14 = var13 != var7 && this.isFilledWithRotation(var3, var10, var11, var13);
               if (!var12 && var14) {
                  var1.consume(
                     var8,
                     var3.getCoordinate(var10, var11, var13, 弟l$ы.X),
                     var3.getCoordinate(var10, var11, var13, 弟l$ы.Y),
                     var3.getCoordinate(var10, var11, var13, 弟l$ы.Z)
                  );
               }

               if (var12 && !var14) {
                  var1.consume(
                     var9,
                     var3.getCoordinate(var10, var11, var13 - 1, 弟l$ы.X),
                     var3.getCoordinate(var10, var11, var13 - 1, 弟l$ы.Y),
                     var3.getCoordinate(var10, var11, var13 - 1, 弟l$ы.Z)
                  );
               }

               var12 = var14;
            }
         }
      }
   }

   public static void цН() {
      AXIS_VALUES = 弟l$ы.values();
   }

   protected boolean isXZRectangleFull(int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = var1; var6 < var2; var6++) {
         if (!this.isZAxisLineFull(var3, var4, var6, var5)) {
            return false;
         }
      }

      return true;
   }

   public void forEachEdge(Ц4$ф var1, boolean var2) {
      this.forEachEdgeOnAxis(var1, Цу.NONE, var2);
      this.forEachEdgeOnAxis(var1, Цу.FORWARD, var2);
      this.forEachEdgeOnAxis(var1, Цу.BACKWARD, var2);
   }

   public boolean isFilledWithRotation(Цу var1, int var2, int var3, int var4) {
      return this.isFilled(
         var1.getCoordinate(var2, var3, var4, 弟l$ы.X), var1.getCoordinate(var2, var3, var4, 弟l$ы.Y), var1.getCoordinate(var2, var3, var4, 弟l$ы.Z)
      );
   }

   public boolean contains(int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var3 >= 0) {
         return var1 < this.xSize && var2 < this.ySize && var3 < this.zSize ? this.isFilled(var1, var2, var3) : false;
      } else {
         return false;
      }
   }

   public int lastFilled(弟l$ы var1, int var2, int var3) {
      if (var2 >= 0 && var3 >= 0) {
         弟l$ы var4 = Цу.FORWARD.rotate(var1);
         弟l$ы var5 = Цу.BACKWARD.rotate(var1);
         if (var2 < this.getSize(var4) && var3 < this.getSize(var5)) {
            int var6 = this.getSize(var1);
            Цу var7 = Цу.from(弟l$ы.X, var1);

            for (int var8 = var6 - 1; var8 >= 0; var8--) {
               if (this.isFilledWithRotation(var7, var8, var2, var3)) {
                  return var8 + 1;
               }
            }

            return 0;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }
}
