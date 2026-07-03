package catlavan.util;

import java.lang.constant.Constable;
import sg.УХ;

public class IntBuffer implements Constable, Comparable {
   int[] data = null;
   int limit;
   int position = 0;

   public void method9763(int var1, int var2) {
      this.ensureCapacity(var2);
      this.data[var1] = var2;
      if (this.limit < var1) {
         this.limit = var1;
      }
   }

   public void reset() {
      this.position = 0;
      this.limit = 0;
   }

   public int get(int var1) {
      return this.data[var1];
   }

   public int getLimit() {
      return this.limit;
   }

   public int[] getArray() {
      return this.data;
   }

   public IntBuffer(int var1) {
      this.limit = 0;
      this.data = new int[var1];
   }

   public int getPosition() {
      return this.position;
   }

   public int[] toArray() {
      int[] var1 = new int[this.limit];
      System.arraycopy(this.data, 0, var1, 0, var1.length);
      return var1;
   }

   public void setPosition(int var1) {
      this.position = var1;
   }

   private void ensureCapacity(int var1) {
      if (var1 >= this.data.length) {
         int var2 = УХ.smallestEncompassingPowerOfTwo(var1 + 1);
         int[] var3 = new int[var2];
         System.arraycopy(this.data, 0, var3, 0, this.data.length);
         this.data = var3;
      }
   }

   public void method2168(int[] var1) {
      this.ensureCapacity(this.position + var1.length - 1);
      int var2 = var1.length;

      for (int var3 = 0; var3 < var2; var3++) {
         this.data[this.position] = var1[var3];
         this.position++;
      }

      if (this.limit < this.position) {
         this.limit = this.position;
      }
   }

   public void put(int var1) {
      this.ensureCapacity(this.position);
      this.data[this.position] = var1;
      this.position++;
      if (this.limit < this.position) {
         this.limit = this.position;
      }
   }

   @Override
   public String toString() {
      return "position: " + this.position + ", limit: " + this.limit + ", capacity: " + this.data.length;
   }
}
