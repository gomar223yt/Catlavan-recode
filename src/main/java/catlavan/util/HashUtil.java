package catlavan.util;

import java.util.function.Supplier;

public class HashUtil implements Supplier {
   public static int hashFloats(float var0, float var1) {
      return 31 * hashFloat(var0) + hashFloat(var1);
   }

   public static int hashBooleans(boolean var0, boolean var1) {
      return 31 * hashBoolean(var0) + hashBoolean(var1);
   }

   public static int hashBoolean(boolean var0) {
      return Boolean.hashCode(var0);
   }

   public static int hashIntObject(int var0, Object var1) {
      return 31 * hashInt(var0) + hashObject(var1);
   }

   public static int hashIntFloat(int var0, float var1) {
      return 31 * hashInt(var0) + hashFloat(var1);
   }

   public static int hashObjectBoolean(Object var0, boolean var1) {
      return 31 * hashObject(var0) + hashBoolean(var1);
   }

   public static int hashObject(Object var0) {
      return var0 == null ? 0 : var0.hashCode();
   }

   public static int hashFloat(float var0) {
      return Float.hashCode(var0);
   }

   public static int method1508(Object var0, Object var1) {
      return 31 * hashObject(var0) + hashObject(var1);
   }

   public static int hashInt(int var0) {
      return var0;
   }
}
