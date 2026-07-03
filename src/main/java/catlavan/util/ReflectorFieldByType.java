package catlavan.util;

import java.lang.reflect.Field;

public class ReflectorFieldByType implements FieldAccessorMixin {
   ReflectClass reflectorClass = null;
   Class fieldType = null;
   int fieldIndex;

   @Override
   public Field getField() {
      Class var1 = this.reflectorClass.resolve();
      if (var1 == null) {
         return null;
      } else {
         Field[] var2 = var1.getDeclaredFields();
         int var3 = 0;

         for (int var4 = 0; var4 < var2.length; var4++) {
            Field var5 = var2[var4];
            if (var5.getType() == this.fieldType) {
               if (var3 == this.fieldIndex) {
                  var5.setAccessible(true);
                  return var5;
               }

               var3++;
            }
         }

         OptiFineLogger.log("(Reflector) Field not present: " + var1.getName() + ".(type: " + this.fieldType + ", index: " + this.fieldIndex + ")");
         return null;
      }
   }

   public ReflectorFieldByType(ReflectClass var1, Class var2) {
      this(var1, var2, 0);
   }

   public ReflectorFieldByType(ReflectClass var1, Class var2, int var3) {
      this.reflectorClass = var1;
      this.fieldType = var2;
      this.fieldIndex = var3;
   }
}
