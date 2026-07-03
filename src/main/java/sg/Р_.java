package sg;

import catlavan.util.ReflectClass;
import catlavan.util.Reflector;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class Р_ implements Supplier {
   public static Field[] _/* $VF was: 8*/(Object var0, Field[] var1, Class var2, Object var3) {
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var1.length; var5++) {
         Field var6 = var1[var5];
         if (var6.getType() == var2) {
            boolean var7 = Modifier.isStatic(var6.getModifiers());
            if ((var0 != null || var7) && (var0 == null || !var7)) {
               var6.setAccessible(true);
               Object var8 = var6.get(var0);
               if (var8 == var3) {
                  var4.add(var6);
               } else if (var8 != null && var3 != null && var8.equals(var3)) {
                  var4.add(var6);
               }
            }
         }
      }

      return var4.toArray(new Field[var4.size()]);
   }

   public static Field _/* $VF was: 8*/(Class var0, Field var1, Class var2, int var3) {
      Field[] var4 = 8(var0, var1, var2);
      return var3 >= 0 && var3 < var4.length ? var4[var3] : null;
   }

   public static Мю _/* $VF was: 8*/(Class var0, Class var1, int var2) {
      Field var3 = 8(var0, var1, var2);
      if (var3 == null) {
         return null;
      } else {
         ReflectClass var4 = new ReflectClass(var0);
         return new Мю(var4, var3.getName());
      }
   }

   private Р_() {
   }

   public static Field[] _/* $VF was: 8*/(Class var0, Class var1) {
      Field[] var2 = var0.getDeclaredFields();
      return 8(var2, var1);
   }

   public static Object _/* $VF was: 8*/(Object var0, Class var1, Class var2, int var3) {
      Мю var4 = 8(var1, var2, var3);
      if (var4 == null) {
         return null;
      } else {
         return !var4.ь必() ? null : Reflector.getField(var0, var4);
      }
   }

   public static Мю _/* $VF was: 8*/(Class var0, Class var1) {
      Field var2 = 8(var0, var1);
      if (var2 == null) {
         return null;
      } else {
         ReflectClass var3 = new ReflectClass(var0);
         return new Мю(var3, var2.getName());
      }
   }

   public static boolean _/* $VF was: 8*/(Object var0, Class var1, Class var2, int var3, Object var4) {
      Мю var5 = 8(var1, var2, var3);
      if (var5 == null) {
         return false;
      } else {
         return !var5.ь必() ? false : Reflector.setField(var0, var5, var4);
      }
   }

   public static Field _/* $VF was: 8*/(Class var0, Class var1, int var2) {
      Field[] var3 = 8(var0, var1);
      return var2 >= 0 && var2 < var3.length ? var3[var2] : null;
   }

   public static Field[] _/* $VF was: 8*/(Field[] var0, Class var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var0.length; var3++) {
         Field var4 = var0[var3];
         if (var4.getType() == var1) {
            var4.setAccessible(true);
            var2.add(var4);
         }
      }

      return var2.toArray(new Field[var2.size()]);
   }

   public static boolean _/* $VF was: 8*/(Object var0, Class var1, Class var2, Object var3) {
      Мю var4 = 8(var1, var2);
      if (var4 == null) {
         return false;
      } else {
         return !var4.ь必() ? false : Reflector.setField(var0, var4, var3);
      }
   }

   public static Field _/* $VF was: 8*/(Class var0, Class var1) {
      Field[] var2 = var0.getDeclaredFields();

      for (int var3 = 0; var3 < var2.length; var3++) {
         Field var4 = var2[var3];
         if (var4.getType() == var1) {
            var4.setAccessible(true);
            return var4;
         }
      }

      return null;
   }

   public static Object _/* $VF was: 8*/(Object var0, Class var1, Class var2) {
      Мю var3 = 8(var1, var2);
      if (var3 == null) {
         return null;
      } else {
         return !var3.ь必() ? null : Reflector.getField(var0, var3);
      }
   }

   public static Field[] _/* $VF was: 8*/(Class var0, Field var1, Class var2) {
      Field[] var3 = var0.getDeclaredFields();
      List var4 = Arrays.asList(var3);
      int var5 = var4.indexOf(var1);
      if (var5 < 0) {
         return new Field[0];
      } else {
         List var6 = var4.subList(var5 + 1, var4.size());
         Field[] var7 = var6.toArray(new Field[var6.size()]);
         return 8(var7, var2);
      }
   }
}
