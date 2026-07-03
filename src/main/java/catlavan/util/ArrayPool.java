package catlavan.util;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.function.Supplier;

public class ArrayPool implements Supplier {
   Class componentType = null;
   ArrayDeque pool;
   int maxSize = 0;

   public synchronized void recycle(Object var1) {
      if (var1 != null) {
         Class var2 = var1.getClass();
         if (var2.getComponentType() != this.componentType) {
            throw new IllegalArgumentException("Wrong component type");
         }

         if (this.pool.size() < this.maxSize) {
            this.pool.add(var1);
         }
      }
   }

   public ArrayPool(Class var1, int var2) {
      this.pool = new ArrayDeque();
      this.componentType = var1;
      this.maxSize = var2;
   }

   public synchronized Object acquire(int var1) {
      Object var2 = this.pool.pollLast();
      if (var2 == null || Array.getLength(var2) < var1) {
         var2 = Array.newInstance(this.componentType, var1);
      }

      return var2;
   }
}
