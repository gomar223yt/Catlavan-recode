package sg;

import it.unimi.dsi.fastutil.objects.ObjectArrays;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;

public class 4ц extends AbstractSet implements Iterable, Collection, Set {
   Object[] storage;
   int maxIndex;
   Comparator comparator;

   private int binarySearch(Object var1) {
      return Arrays.binarySearch(this.storage, 0, this.maxIndex, var1, this.comparator);
   }

   private Object func_226184_e_(int var1) {
      return this.storage[var1];
   }

   @Override
   public boolean contains(Object var1) {
      int var2 = this.binarySearch(var1);
      return var2 >= 0;
   }

   private static Object[] cast(Object[] var0) {
      return var0;
   }

   private void func_226183_d_(int var1) {
      this.maxIndex--;
      if (var1 != this.maxIndex) {
         System.arraycopy(this.storage, var1 + 1, this.storage, var1, this.maxIndex - var1);
      }

      this.storage[this.maxIndex] = null;
   }

   public Object getSmallest() {
      return this.func_226184_e_(0);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         if (var1 instanceof 4ц) {
            4ц var2 = (4ц)var1;
            if (this.comparator.equals(var2.comparator)) {
               return this.maxIndex == var2.maxIndex && Arrays.equals(this.storage, var2.storage);
            }
         }

         return super.equals(var1);
      }
   }

   @Override
   public boolean add(Object var1) {
      int var2 = this.binarySearch(var1);
      if (var2 >= 0) {
         return false;
      } else {
         int var3 = func_226179_b_(var2);
         this.func_226176_a_(var1, var3);
         return true;
      }
   }

   private static int func_226179_b_(int var0) {
      return -var0 - 1;
   }

   private void func_226181_c_(int var1) {
      if (var1 > this.storage.length) {
         if (this.storage != ObjectArrays.DEFAULT_EMPTY_ARRAY) {
            var1 = (int)Math.max(Math.min((long)this.storage.length + (long)(this.storage.length >> 1), 2147483639L), (long)var1);
         } else if (var1 < 10) {
            var1 = 10;
         }

         Object[] var2 = new Object[var1];
         System.arraycopy(this.storage, 0, var2, 0, this.maxIndex);
         this.storage = cast(var2);
      }
   }

   private void func_226176_a_(Object var1, int var2) {
      this.func_226181_c_(this.maxIndex + 1);
      if (var2 != this.maxIndex) {
         System.arraycopy(this.storage, var2, this.storage, var2 + 1, this.maxIndex - var2);
      }

      this.storage[var2] = var1;
      this.maxIndex++;
   }

   private _ц/* $VF was: 4ц*/(int var1, Comparator var2) {
      this.comparator = var2;
      if (var1 < 0) {
         throw new IllegalArgumentException("Initial capacity (" + var1 + ") is negative");
      } else {
         this.storage = cast(new Object[var1]);
      }
   }

   public Object func_226175_a_(Object var1) {
      int var2 = this.binarySearch(var1);
      if (var2 >= 0) {
         return this.func_226184_e_(var2);
      } else {
         this.func_226176_a_(var1, func_226179_b_(var2));
         return var1;
      }
   }

   @Override
   public Object[] toArray() {
      return (Object[])this.storage.clone();
   }

   @Override
   public void clear() {
      Arrays.fill(this.storage, 0, this.maxIndex, null);
      this.maxIndex = 0;
   }

   @Override
   public Object[] toArray(Object[] var1) {
      if (var1.length < this.maxIndex) {
         return Arrays.copyOf(this.storage, this.maxIndex, (Class<? extends Object[]>)var1.getClass());
      } else {
         System.arraycopy(this.storage, 0, var1, 0, this.maxIndex);
         if (var1.length > this.maxIndex) {
            var1[this.maxIndex] = null;
         }

         return var1;
      }
   }

   @Override
   public int size() {
      return this.maxIndex;
   }

   @Override
   public boolean remove(Object var1) {
      int var2 = this.binarySearch(var1);
      if (var2 >= 0) {
         this.func_226183_d_(var2);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Iterator iterator() {
      return new 4ц$西(this);
   }

   public static 4ц newSet(int var0) {
      return new 4ц(var0, Comparator.naturalOrder());
   }
}
