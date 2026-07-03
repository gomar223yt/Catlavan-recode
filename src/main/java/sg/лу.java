package sg;

import catlavan.manager.KeybindListenerList;
import catlavan.util.OptiFineLogger;
import catlavan.util.PrimitiveCodecInterface;
import catlavan.util.ReflectClass;
import catlavan.util.Reflector;
import java.lang.reflect.Method;
import java.util.ArrayList;

public class лу implements PrimitiveCodecInterface {
   boolean Ъх;
   Method ы;
   ReflectClass Ъ = null;
   Class[] Ъ;
   String ЪФ = null;

   public boolean _ч/* $VF was: 3ч*/() {
      return this.Ъх ? this.ы != null : this.7() != null;
   }

   public Object _/* $VF was: 3*/(Object var1) {
      return Reflector.invokeStaticObject(this, var1);
   }

   public float _/* $VF was: 7*/(Object... var1) {
      return Reflector.invokeStaticFloat(this, var1);
   }

   public void _4/* $VF was: 34*/() {
      this.Ъх = true;
      this.ы = null;
   }

   public float _/* $VF was: 7*/(Object var1) {
      return Reflector.invokeStaticFloat(this, var1);
   }

   public boolean _/* $VF was: 3*/(Object var1) {
      return Reflector.invokeStaticBoolean(this, var1);
   }

   public int _/* $VF was: 7*/(Object... var1) {
      return Reflector.invokeStaticInt(this, var1);
   }

   public лу(ReflectClass var1, String var2) {
      this(var1, var2, (Class[])null);
   }

   public double _/* $VF was: 7*/(Object var1) {
      return Reflector.invokeStaticDouble(this, var1);
   }

   public String _/* $VF was: 3*/(Object var1) {
      return Reflector.invokeStaticString(this, var1);
   }

   public Method _/* $VF was: 7*/() {
      if (this.Ъх) {
         return this.ы;
      } else {
         this.Ъх = true;
         Class var1 = this.Ъ.resolve();
         if (var1 == null) {
            return null;
         } else {
            if (this.Ъ == null) {
               Method[] var2 = 7(var1, this.ЪФ);
               if (var2.length <= 0) {
                  OptiFineLogger.log("(Reflector) Method not present: " + var1.getName() + "." + this.ЪФ);
                  return null;
               }

               if (var2.length > 1) {
                  OptiFineLogger.warn("(Reflector) More than one method found: " + var1.getName() + "." + this.ЪФ);

                  for (int var3 = 0; var3 < var2.length; var3++) {
                     Method var4 = var2[var3];
                     OptiFineLogger.warn("(Reflector)  - " + var4);
                  }

                  return null;
               }

               this.ы = var2[0];
            } else {
               this.ы = 7(var1, this.ЪФ, this.Ъ);
            }

            if (this.ы == null) {
               OptiFineLogger.log("(Reflector) Method not present: " + var1.getName() + "." + this.ЪФ);
               return null;
            } else {
               this.ы.setAccessible(true);
               return this.ы;
            }
         }
      }
   }

   public void РД() {
      Method var1 = this.7();
   }

   public String Е(Object... var1) {
      return Reflector.invokeStaticString(this, var1);
   }

   public static Method _/* $VF was: 7*/(Class var0, String var1, Class[] var2) {
      Method[] var3 = var0.getDeclaredMethods();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Method var5 = var3[var4];
         if (var5.getName().equals(var1)) {
            Class[] var6 = var5.getParameterTypes();
            if (Reflector.classArraysEqual(var2, var6)) {
               return var5;
            }
         }
      }

      return null;
   }

   public Object _/* $VF was: 3*/(Object... var1) {
      return Reflector.invokeStaticObject(this, var1);
   }

   public лу(ReflectClass var1, String var2, Class[] var3) {
      this.Ъ = null;
      this.Ъх = false;
      this.ы = null;
      this.Ъ = var1;
      this.ЪФ = var2;
      this.Ъ = var3;
      KeybindListenerList.method4608(this);
   }

   public void _/* $VF was: 7*/(Object... var1) {
      Reflector.invokeStaticVoid(this, var1);
   }

   public double _/* $VF was: 7*/(Object... var1) {
      return Reflector.invokeStaticDouble(this, var1);
   }

   public boolean _/* $VF was: 7*/(Object... var1) {
      return Reflector.invokeStaticBoolean(this, var1);
   }

   public int _/* $VF was: 7*/(Object var1) {
      return Reflector.invokeStaticInt(this, var1);
   }

   public static Method[] _/* $VF was: 7*/(Class var0, String var1) {
      ArrayList var2 = new ArrayList();
      Method[] var3 = var0.getDeclaredMethods();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Method var5 = var3[var4];
         if (var5.getName().equals(var1)) {
            var2.add(var5);
         }
      }

      return var2.toArray(new Method[var2.size()]);
   }

   public Class _/* $VF was: 3*/() {
      Method var1 = this.7();
      return var1 == null ? null : var1.getReturnType();
   }
}
