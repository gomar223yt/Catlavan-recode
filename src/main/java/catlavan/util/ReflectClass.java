package catlavan.util;

import catlavan.manager.KeybindListenerList;
import sg.Мю;
import sg.лу;

public class ReflectClass implements PrimitiveCodecInterface {
   String className = null;
   boolean resolved = false;
   Class clazz = null;

   public ReflectClass(Class var1) {
      this.clazz = var1;
      this.className = var1.getName();
      this.resolved = true;
   }

   public boolean isResolved() {
      return this.resolve() != null;
   }

   public boolean isInstance(Object var1) {
      return this.resolve() == null ? false : this.resolve().isInstance(var1);
   }

   public Мю getField(String var1) {
      return new Мю(this, var1);
   }

   public ReflectorConstructor getConstructor(Class[] var1) {
      return new ReflectorConstructor(this, var1);
   }

   public String getName() {
      return this.className;
   }

   public лу getMethod(String var1, Class[] var2) {
      return new лу(this, var1, var2);
   }

   public Class resolve() {
      if (this.resolved) {
         return this.clazz;
      } else {
         this.resolved = true;
         this.clazz = Class.forName(this.className);
         return this.clazz;
      }
   }

   public ReflectClass(String var1) {
      this.className = var1;
      KeybindListenerList.method4608(this);
   }

   @Override
   public void log() {
      Class var1 = this.resolve();
   }

   public лу getMethodByName(String var1) {
      return new лу(this, var1);
   }
}
