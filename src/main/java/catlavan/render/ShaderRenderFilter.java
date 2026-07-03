package catlavan.render;

import catlavan.util.BlockFilter;
import java.lang.constant.Constable;
import sg.1У;
import sg.2衣;
import sg.Фн;
import sg.йщ;

public class ShaderRenderFilter implements Constable, Comparable {
   public static boolean matchesIntArray(int var0, int[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var1[var2] == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean matchesBlockStateArray(йщ var0, BlockFilter[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            BlockFilter var3 = var1[var2];
            if (var3.matchesBlockState(var0)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean matchesBlockIdArray(int var0, BlockFilter[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            BlockFilter var3 = var1[var2];
            if (var3.getBlockId() == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean matchesFormatArray(Фн var0, Фн[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var1[var2] == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean matchesBlockMetaArray(int var0, int var1, BlockFilter[] var2) {
      if (var2 == null) {
         return true;
      } else {
         for (int var3 = 0; var3 < var2.length; var3++) {
            BlockFilter var4 = var2[var3];
            if (var4.matches(var0, var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean matchesEntityTypeArray(1У var0, 2衣[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            2衣 var3 = var1[var2];
            if (var3 != null && var3.л() == var0) {
               return true;
            }
         }

         return false;
      }
   }
}
