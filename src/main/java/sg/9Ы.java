package sg;

import com.google.common.collect.Lists;
import com.google.common.math.DoubleMath;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public abstract class 9Ы implements Supplier {
   Ц4 part;
   9Ы[] projectionCache;

   public double getAllowedOffset(弟l$ы var1, эл var2, double var3) {
      return this.getAllowedOffset(Цу.from(var1, 弟l$ы.X), var2, var3);
   }

   public void forEachBox(lЪ var1) {
      DoubleList var2 = this.getValues(弟l$ы.X);
      DoubleList var3 = this.getValues(弟l$ы.Y);
      DoubleList var4 = this.getValues(弟l$ы.Z);
      this.part
         .forEachBox(
            (var4x, var5, var6, var7, var8, var9) -> var1.consume(
                  var2.getDouble(var4x), var3.getDouble(var5), var4.getDouble(var6), var2.getDouble(var7), var3.getDouble(var8), var4.getDouble(var9)
               ),
            true
         );
   }

   public boolean isEmpty() {
      return this.part.isEmpty();
   }

   _Ы/* $VF was: 9Ы*/(Ц4 var1) {
      this.part = var1;
   }

   public double max(弟l$ы var1, double var2, double var4) {
      弟l$ы var6 = Цу.FORWARD.rotate(var1);
      弟l$ы var7 = Цу.BACKWARD.rotate(var1);
      int var8 = this.getClosestIndex(var6, var2);
      int var9 = this.getClosestIndex(var7, var4);
      int var10 = this.part.lastFilled(var1, var8, var9);
      return var10 <= 0 ? Double.NEGATIVE_INFINITY : this.getValueUnchecked(var1, var10);
   }

   public 8衣 rayTrace(Ды var1, Ды var2, цМ var3) {
      if (this.isEmpty()) {
         return null;
      } else {
         Ды var4 = var2.subtract(var1);
         if (var4.lengthSquared() < 1.0E-7) {
            return null;
         } else {
            Ды var5 = var1.add(var4.scale(0.001));
            return this.contains(var5.x - (double)var3.getX(), var5.y - (double)var3.getY(), var5.z - (double)var3.getZ())
               ? new 8衣(var5, 弟l.getFacingFromVector(var4.x, var4.y, var4.z).getOpposite(), var3, true)
               : эл.rayTrace(this.toBoundingBoxList(), var1, var2, var3);
         }
      }
   }

   protected double getAllowedOffset(Цу var1, эл var2, double var3) {
      if (this.isEmpty()) {
         return var3;
      } else if (Math.abs(var3) < 1.0E-7) {
         return 0.0;
      } else {
         Цу var5 = var1.reverse();
         弟l$ы var6 = var5.rotate(弟l$ы.X);
         弟l$ы var7 = var5.rotate(弟l$ы.Y);
         弟l$ы var8 = var5.rotate(弟l$ы.Z);
         double var9 = var2.getMax(var6);
         double var11 = var2.getMin(var6);
         int var13 = this.getClosestIndex(var6, var11 + 1.0E-7);
         int var14 = this.getClosestIndex(var6, var9 - 1.0E-7);
         int var15 = Math.max(0, this.getClosestIndex(var7, var2.getMin(var7) + 1.0E-7));
         int var16 = Math.min(this.part.getSize(var7), this.getClosestIndex(var7, var2.getMax(var7) - 1.0E-7) + 1);
         int var17 = Math.max(0, this.getClosestIndex(var8, var2.getMin(var8) + 1.0E-7));
         int var18 = Math.min(this.part.getSize(var8), this.getClosestIndex(var8, var2.getMax(var8) - 1.0E-7) + 1);
         int var19 = this.part.getSize(var6);
         if (var3 > 0.0) {
            for (int var20 = var14 + 1; var20 < var19; var20++) {
               for (int var21 = var15; var21 < var16; var21++) {
                  for (int var22 = var17; var22 < var18; var22++) {
                     if (this.part.containsWithRotation(var5, var20, var21, var22)) {
                        double var23 = this.getValueUnchecked(var6, var20) - var9;
                        if (var23 >= -1.0E-7) {
                           var3 = Math.min(var3, var23);
                        }

                        return var3;
                     }
                  }
               }
            }
         } else if (var3 < 0.0) {
            for (int var25 = var13 - 1; var25 >= 0; var25--) {
               for (int var26 = var15; var26 < var16; var26++) {
                  for (int var27 = var17; var27 < var18; var27++) {
                     if (this.part.containsWithRotation(var5, var25, var26, var27)) {
                        double var28 = this.getValueUnchecked(var6, var25 + 1) - var11;
                        if (var28 <= 1.0E-7) {
                           var3 = Math.max(var3, var28);
                        }

                        return var3;
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   protected abstract DoubleList getValues(弟l$ы var1);

   public List toBoundingBoxList() {
      ArrayList var1 = Lists.newArrayList();
      this.forEachBox((var1x, var3, var5, var7, var9, var11) -> var1.add(new эл(var1x, var3, var5, var7, var9, var11)));
      return var1;
   }

   private 9Ы doProject(弟l var1) {
      弟l$ы var2 = var1.getAxis();
      弟l$ж var3 = var1.getAxisDirection();
      DoubleList var4 = this.getValues(var2);
      if (var4.size() == 2 && DoubleMath.fuzzyEquals(var4.getDouble(0), 0.0, 1.0E-7) && DoubleMath.fuzzyEquals(var4.getDouble(1), 1.0, 1.0E-7)) {
         return this;
      } else {
         int var5 = this.getClosestIndex(var2, var3 == 弟l$ж.POSITIVE ? 0.9999999 : 1.0E-7);
         return new 31(this, var2, var5);
      }
   }

   public 9Ы withOffset(double var1, double var3, double var5) {
      return (9Ы)(this.isEmpty()
         ? OЯ.empty()
         : new ПЗ(this.part, new МI(this.getValues(弟l$ы.X), var1), new МI(this.getValues(弟l$ы.Y), var3), new МI(this.getValues(弟l$ы.Z), var5)));
   }

   public эл getBoundingBox() {
      if (this.isEmpty()) {
         throw (UnsupportedOperationException)诶У.pauseDevMode(new UnsupportedOperationException("No bounds for empty shape."));
      } else {
         return new эл(this.getStart(弟l$ы.X), this.getStart(弟l$ы.Y), this.getStart(弟l$ы.Z), this.getEnd(弟l$ы.X), this.getEnd(弟l$ы.Y), this.getEnd(弟l$ы.Z));
      }
   }

   @Override
   public String toString() {
      return this.isEmpty() ? "EMPTY" : "VoxelShape[" + this.getBoundingBox() + "]";
   }

   public 9Ы simplify() {
      9Ы[] var1 = new 9Ы[]{OЯ.empty()};
      this.forEachBox((var1x, var3, var5, var7, var9, var11) -> var1[0] = OЯ.combine(var1[0], OЯ.create(var1x, var3, var5, var7, var9, var11), 弟3.OR));
      return var1[0];
   }

   protected int getClosestIndex(弟l$ы var1, double var2) {
      return УХ.binarySearch(0, this.part.getSize(var1) + 1, var4 -> {
         if (var4 < 0) {
            return false;
         } else {
            return var4 > this.part.getSize(var1) ? true : var2 < this.getValueUnchecked(var1, var4);
         }
      }) - 1;
   }

   public double getEnd(弟l$ы var1) {
      int var2 = this.part.getEnd(var1);
      return var2 <= 0 ? Double.NEGATIVE_INFINITY : this.getValueUnchecked(var1, var2);
   }

   public void forEachEdge(lЪ var1) {
      this.part
         .forEachEdge(
            (var2, var3, var4, var5, var6, var7) -> var1.consume(
                  this.getValueUnchecked(弟l$ы.X, var2),
                  this.getValueUnchecked(弟l$ы.Y, var3),
                  this.getValueUnchecked(弟l$ы.Z, var4),
                  this.getValueUnchecked(弟l$ы.X, var5),
                  this.getValueUnchecked(弟l$ы.Y, var6),
                  this.getValueUnchecked(弟l$ы.Z, var7)
               ),
            true
         );
   }

   protected double getValueUnchecked(弟l$ы var1, int var2) {
      return this.getValues(var1).getDouble(var2);
   }

   public 9Ы project(弟l var1) {
      if (!this.isEmpty() && this != OЯ.fullCube()) {
         if (this.projectionCache != null) {
            9Ы var2 = this.projectionCache[var1.ordinal()];
            if (var2 != null) {
               return var2;
            }
         } else {
            this.projectionCache = new 9Ы[6];
         }

         9Ы var3 = this.doProject(var1);
         this.projectionCache[var1.ordinal()] = var3;
         return var3;
      } else {
         return this;
      }
   }

   protected boolean contains(double var1, double var3, double var5) {
      return this.part.contains(this.getClosestIndex(弟l$ы.X, var1), this.getClosestIndex(弟l$ы.Y, var3), this.getClosestIndex(弟l$ы.Z, var5));
   }

   public double getStart(弟l$ы var1) {
      int var2 = this.part.getStart(var1);
      return var2 >= this.part.getSize(var1) ? Double.POSITIVE_INFINITY : this.getValueUnchecked(var1, var2);
   }
}
