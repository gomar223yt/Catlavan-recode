package catlavan.util;

import java.util.function.Consumer;
import sg.Мю;

public class ReflectArrayField implements Consumer {
   Class elementType;
   Мю[] fieldAccessors;
   ReflectClass ownerClass;
   int fieldCount;

   public void setElement(Object var1, int var2, Object var3) {
      Reflector.setEnumGroupField(var1, this, var2, var3);
   }

   public Class getElementType() {
      return this.elementType;
   }

   public Object getElement(Object var1, int var2) {
      return Reflector.getEnumGroupFieldOnObject(var1, this, var2);
   }

   public boolean isFullyResolved() {
      if (this.fieldAccessors == null) {
         return false;
      } else {
         for (int var1 = 0; var1 < this.fieldAccessors.length; var1++) {
            Мю var2 = this.fieldAccessors[var1];
            if (!var2.ь必()) {
               return false;
            }
         }

         return true;
      }
   }

   public ReflectArrayField(ReflectClass var1, Class var2, int var3) {
      this.ownerClass = var1;
      this.elementType = var2;
      this.fieldCount = var3;
      if (var1.isResolved() && var2 != null) {
         this.fieldAccessors = new Мю[var3];

         for (int var4 = 0; var4 < this.fieldAccessors.length; var4++) {
            this.fieldAccessors[var4] = new Мю(var1, var2, var4);
         }
      }
   }

   public int getFieldCount() {
      return this.fieldCount;
   }

   public Мю getFieldAccessor(int var1) {
      return var1 >= 0 && var1 < this.fieldAccessors.length ? this.fieldAccessors[var1] : null;
   }

   public ReflectClass getOwnerClass() {
      return this.ownerClass;
   }
}
