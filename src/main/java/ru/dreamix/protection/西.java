package ru.dreamix.protection;

import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public class 西 extends ClassLoader implements Supplier {
   ConcurrentHashMap й = new ConcurrentHashMap();
   static char[] й;
   static ThreadLocal ы;

   @Override
   public URL getResource(String var1) {
      URL var2 = super.getResource(var1);
      return var2 == null ? super.getResource("assets/minecraft/font/" + l("s" + var1 + "s")) : var2;
   }

   @Override
   protected Class findClass(String var1) {
      Class var2 = this.findLoadedClass(var1);
      if (var2 != null) {
         return var2;
      } else {
         long var3 = а(var1.getBytes(StandardCharsets.UTF_8));
         if (this.й.containsKey(var3)) {
            byte[] var5 = (byte[])this.й.get(var3);
            Class var6 = this.defineClass(var1, var5, 0, var5.length);
            this.й.remove(var3);
            return var6;
         } else {
            return super.findClass(var1);
         }
      }
   }

   private void а(ConcurrentHashMap var1) {
      InputStream var2 = Bootstrapper.class.getResourceAsStream("/Й.dvm");
      byte[] var3 = var2.readAllBytes();
      InputStream var4 = Bootstrapper.class.getResourceAsStream("/Л.dvm");
      byte[] var5 = var4.readAllBytes();
      byte[] var6 = new byte[var5.length - 4];

      for (int var7 = 0; var7 < var5.length - 4; var7++) {
         var6[var7] = (byte)(var5[var7 + 4] ^ (var5[var7 % 4] ^ var5[0] + ~var5[1]) + ~var7 + var5[0] + (var7 + var5[0] ^ var5[1]));
      }

      for (String var10 : new String(var6, StandardCharsets.UTF_8).split("\n")) {
         String[] var11 = var10.split(":");
         String var12 = var11[0];
         byte[] var13 = var12.getBytes();
         int var14 = Integer.parseInt(var11[1].split("-")[0]);
         int var15 = Integer.parseInt(var11[1].split("-")[1]);
         byte[] var16 = new byte[var15];

         for (int var17 = var14; var17 < var14 + var15; var17++) {
            int var18 = var17 - var14;
            var16[var18] = var3[var17];
            var16[var18] ^= (byte)(
               (~(var18 ^ var5[var18 % 4]) ^ var5[0] + ~var5[1]) + ~var5[2] + var5[1]
                  ^ var13[var18 % var13.length]
                  ^ var16.length
                  ^ var13.length
                  ^ var13[0] + var13[var13.length - 1]
            );
         }

         var1.put(Long.valueOf(var12), var16);
      }

      if (var4 != null) {
         var4.close();
      }

      if (var2 != null) {
         var2.close();
      }
   }

   private static String а(byte[] var0) {
      char[] var1 = new char[var0.length * 2];

      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = var0[var2] & 255;
         var1[var2 * 2] = й[var3 >>> 4];
         var1[var2 * 2 + 1] = й[var3 & 15];
      }

      return new String(var1);
   }

   public static long а(byte[] var0) {
      long var1 = -3750763034362895579L;

      for (byte var6 : var0) {
         var1 ^= (long)(var6 & 255);
         var1 *= 1099511628211L;
      }

      return var1;
   }

   public 西(ClassLoader var1) {
      super(var1);
   }

   public static void Ъц() {
      й = "0123456789abcdef".toCharArray();
      ы = ThreadLocal.withInitial(() -> MessageDigest.getInstance("MD5"));
   }

   public static String l(String var0) {
      return а(((MessageDigest)ы.get()).digest(var0.getBytes(StandardCharsets.UTF_8)));
   }

   public static void а(String var0, String var1, String var2, String var3, String var4) {
      西 var5 = new 西(西.class.getClassLoader());
      var5.а(var5.й);
      System.setProperty("sun.font.layout.ffm", "false");
      Thread.currentThread().setContextClassLoader(var5);
      var5.loadClass("sg.西")
         .getMethod("fZoq", String[].class)
         .invoke(
            null,
            new String[]{
               "--username",
               var4,
               "--version",
               var0,
               "--gameDir",
               var2,
               "--assetsDir",
               var1,
               "--assetIndex",
               var3,
               "--accessToken",
               "0",
               "--userProperties",
               "{}",
               "--versionType",
               "modified",
               "--width",
               "925",
               "--height",
               "530"
            }
         );
   }
}
