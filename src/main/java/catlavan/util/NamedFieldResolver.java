package catlavan.util;

import java.lang.reflect.Field;

public class NamedFieldResolver implements FieldAccessorMixin {
   ReflectClass classSupplier = null;
   String fieldName = null;

   public NamedFieldResolver(ReflectClass var1, String var2) {
      this.classSupplier = var1;
      this.fieldName = var2;
   }

   private Field method9373(Class var1, String var2) {
      Field[] var3 = var1.getDeclaredFields();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Field var5 = var3[var4];
         if (var5.getName().equals(var2)) {
            return var5;
         }
      }

      if (var1 == Object.class) {
         throw new NoSuchFieldException(var2);
      } else {
         return this.method9373(var1.getSuperclass(), var2);
      }
   }

   @Override
   public Field getField() {
      Class var1 = this.classSupplier.resolve();
      if (var1 == null) {
         return null;
      } else {
         Field var2 = this.method9373(var1, this.fieldName);
         var2.setAccessible(true);
         return var2;
      }
   }
}
