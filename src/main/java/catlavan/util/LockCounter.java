package catlavan.util;

import java.util.function.Supplier;

public class LockCounter implements Supplier {
   int lockCount;

   public boolean isLocked() {
      return this.lockCount > 0;
   }

   public boolean lock() {
      this.lockCount++;
      return this.lockCount == 1;
   }

   public int getLockCount() {
      return this.lockCount;
   }

   @Override
   public String toString() {
      return "lockCount: " + this.lockCount;
   }

   public boolean unlock() {
      if (this.lockCount <= 0) {
         return false;
      } else {
         this.lockCount--;
         return this.lockCount == 0;
      }
   }
}
