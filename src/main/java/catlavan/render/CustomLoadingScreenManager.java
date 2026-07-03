package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.DimensionUtil;
import catlavan.util.StringUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;
import java.util.Set;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import sg.УК;
import sg.мд;
import sg.юп;
import sg.яИ;

public class CustomLoadingScreenManager implements Runnable {
   static УК[] loadingScreens;
   static int minDimensionId = 0;

   public static void logInfo(String var0) {
      Config.log("CustomLoadingScreen: " + var0);
   }

   public static УК getLoadingScreenForDimension() {
      if (loadingScreens == null) {
         return null;
      } else {
         мд var0 = яИ.lastDimensionType;
         if (var0 == null) {
            return null;
         } else {
            int var1 = DimensionUtil.getDimensionKeyOrdinal(var0);
            int var2 = var1 - minDimensionId;
            УК var3 = null;
            if (var2 >= 0 && var2 < loadingScreens.length) {
               var3 = loadingScreens[var2];
            }

            return var3;
         }
      }
   }

   private static Pair loadScreensFromDisk() {
      String var0 = "optifine/gui/loading/background";
      String var1 = ".png";
      String[] var2 = юп.9(var0, var1);
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         String var6 = StringUtil.replaceSingle(var5, var0, var1);
         int var7 = Config.parseInt(var6, Integer.MIN_VALUE);
         if (var7 == Integer.MIN_VALUE) {
            method5498("Invalid dimension ID: " + var6 + ", path: " + var5);
         } else {
            var3.put(var7, var5);
         }
      }

      Set var15 = var3.keySet();
      Integer[] var16 = var15.toArray(new Integer[var15.size()]);
      Arrays.sort(var16);
      if (var16.length <= 0) {
         return new ImmutablePair((УК[])null, 0);
      } else {
         String var17 = "optifine/gui/loading/loading.properties";
         Properties var18 = юп.9(var17, "CustomLoadingScreens");
         int var8 = var16[0];
         int var9 = var16[var16.length - 1];
         int var10 = var9 - var8 + 1;
         УК[] var11 = new УК[var10];

         for (int var12 = 0; var12 < var16.length; var12++) {
            Integer var13 = var16[var12];
            String var14 = (String)var3.get(var13);
            var11[var13 - var8] = УК.Т(var14, var13, var18);
         }

         return new ImmutablePair(var11, var8);
      }
   }

   public static void clear() {
      loadingScreens = null;
      minDimensionId = 0;
   }

   public static void method5498(String var0) {
      Config.warn("CustomLoadingScreen: " + var0);
   }

   public static void reload() {
      loadingScreens = null;
      minDimensionId = 0;
      Pair var0 = loadScreensFromDisk();
      loadingScreens = (УК[])var0.getLeft();
      minDimensionId = (Integer)var0.getRight();
   }
}
