package catlavan.util;

import catlavan.manager.KeybindListenerList;
import java.lang.reflect.Constructor;

public class ReflectorConstructor implements PrimitiveCodecInterface {
   ReflectClass reflectorClass = null;
   Class[] paramTypes = null;
   boolean resolved = false;
   Constructor cachedConstructor = null;

   public ReflectorConstructor(ReflectClass var1, Class[] var2) {
      this.reflectorClass = var1;
      this.paramTypes = var2;
      KeybindListenerList.method4608(this);
   }

   private static Constructor method7618(Class var0, Class[] var1) {
      Constructor[] var2 = var0.getDeclaredConstructors();

      for (int var3 = 0; var3 < var2.length; var3++) {
         Constructor var4 = var2[var3];
         Class[] var5 = var4.getParameterTypes();
         if (Reflector.classArraysEqual(var1, var5)) {
            return var4;
         }
      }

      return null;
   }

   public Object method7148(Object... var1) {
      return Reflector.newInstance(this, var1);
   }

   @Override
   public void log() {
      Constructor var1 = this.method5767();
   }

   public Constructor method5767() {
      if (this.resolved) {
         return this.cachedConstructor;
      } else {
         this.resolved = true;
         Class var1 = this.reflectorClass.resolve();
         if (var1 == null) {
            return null;
         } else {
            this.cachedConstructor = method7618(var1, this.paramTypes);
            if (this.cachedConstructor == null) {
               OptiFineLogger.info("(Reflector) Constructor not present: " + var1.getName() + ", params: " + ArrayUtil.objectArrayToString(this.paramTypes));
            }

            if (this.cachedConstructor != null) {
               this.cachedConstructor.setAccessible(true);
            }

            return this.cachedConstructor;
         }
      }
   }

   public boolean exists() {
      return this.resolved ? this.cachedConstructor != null : this.method5767() != null;
   }

   public void invalidate() {
      this.resolved = true;
      this.cachedConstructor = null;
   }
}
