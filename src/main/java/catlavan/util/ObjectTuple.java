package catlavan.util;

import catlavan.lib.optifine.Config;
import java.util.function.Supplier;

public class ObjectTuple implements Supplier {
   Object[] elements;
   int cachedHashCode = 0;

   private static boolean nullSafeEquals(Object var0, Object var1) {
      if (var0 == var1) {
         return true;
      } else if (var0 == null) {
         return false;
      } else {
         return var1 == null ? false : var0.equals(var1);
      }
   }

   public ObjectTuple(Object var1, Object var2, Object var3) {
      this(new Object[]{var1, var2, var3});
   }

   private Object[] getElementsInternal() {
      return this.elements;
   }

   public Object[] getElements() {
      return (Object[])this.elements.clone();
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ObjectTuple)) {
         return false;
      } else {
         ObjectTuple var2 = (ObjectTuple)var1;
         Object[] var3 = var2.getElementsInternal();
         if (var3.length != this.elements.length) {
            return false;
         } else {
            for (int var4 = 0; var4 < this.elements.length; var4++) {
               if (!nullSafeEquals(this.elements[var4], var3[var4])) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public ObjectTuple(Object var1, Object var2) {
      this(new Object[]{var1, var2});
   }

   @Override
   public int hashCode() {
      if (this.cachedHashCode == 0) {
         this.cachedHashCode = 7;

         for (int var1 = 0; var1 < this.elements.length; var1++) {
            Object var2 = this.elements[var1];
            if (var2 != null) {
               this.cachedHashCode = 31 * this.cachedHashCode + var2.hashCode();
            }
         }
      }

      return this.cachedHashCode;
   }

   public ObjectTuple(Object[] var1) {
      this.elements = (Object[])var1.clone();
   }

   public ObjectTuple(Object var1, Object var2, Object var3, Object var4) {
      this(new Object[]{var1, var2, var3, var4});
   }

   @Override
   public String toString() {
      return "[" + Config.joinObjects(this.elements) + "]";
   }
}
