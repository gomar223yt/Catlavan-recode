package catlavan.util;

import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.function.BiConsumer;

public class StringUtil implements BiConsumer {
   public static boolean endsWithAny(String var0, String[] var1) {
      if (var0 == null) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            String var3 = var1[var2];
            if (var0.endsWith(var3)) {
               return true;
            }
         }

         return false;
      }
   }

   public static String[] splitByChars(String var0, String var1) {
      if (var0 != null && var0.length() > 0) {
         if (var1 == null) {
            return new String[]{var0};
         } else {
            ArrayList var2 = new ArrayList();
            int var3 = 0;

            for (int var4 = 0; var4 < var0.length(); var4++) {
               char var5 = var0.charAt(var4);
               if (charInString(var5, var1)) {
                  var2.add(var0.substring(var3, var4));
                  var3 = var4 + 1;
               }
            }

            var2.add(var0.substring(var3, var0.length()));
            return var2.toArray(new String[var2.size()]);
         }
      } else {
         return new String[0];
      }
   }

   public static int parseIntOrDefault(String var0, int var1) {
      return var0 == null ? var1 : Integer.parseInt(var0);
   }

   public static String replaceFirstMatch(String var0, String[] var1, String[] var2) {
      var0 = removeSuffixes(var0, var1);
      return removePrefixes(var0, var2);
   }

   public static String removePrefix(String var0, String var1) {
      if (var0 != null && var1 != null) {
         if (var0.startsWith(var1)) {
            var0 = var0.substring(var1.length());
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static String ensureEndsWith(String var0, String var1) {
      if (var0 != null && var1 != null) {
         return var0.endsWith(var1) ? var0 : var1 + var0;
      } else {
         return var0;
      }
   }

   public static String replaceIfEndsWith(String var0, String var1, String var2) {
      if (var0 == null || var1 == null) {
         return var0;
      } else if (!var0.endsWith(var1)) {
         return var0;
      } else {
         if (var2 == null) {
            var2 = "";
         }

         var0 = var0.substring(0, var0.length() - var1.length());
         return var0 + var2;
      }
   }

   public static String padLeft(String var0, int var1, char var2) {
      if (var0 == null) {
         var0 = "";
      }

      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         int var4 = var1 - var0.length();

         while (var3.length() < var4) {
            var3.append(var2);
         }

         return var3.toString() + var0;
      }
   }

   private static boolean matchesWithWildcardChar(String var0, String var1, char var2) {
      if (var0 != null && var1 != null) {
         if (var0.length() != var1.length()) {
            return false;
         } else {
            for (int var3 = 0; var3 < var1.length(); var3++) {
               char var4 = var1.charAt(var3);
               if (var4 != var2 && var0.charAt(var3) != var4) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return var0 == var1;
      }
   }

   public static String padRight(String var0, int var1, char var2) {
      if (var0 == null) {
         var0 = "";
      }

      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder(var0);

         while (var3.length() < var1) {
            var3.append(var2);
         }

         return var3.toString();
      }
   }

   public static String[] removeRange(String[] var0, int var1, int var2) {
      if (var0 == null) {
         return var0;
      } else if (var2 > 0 && var1 < var0.length) {
         if (var1 >= var2) {
            return var0;
         } else {
            ArrayList var3 = new ArrayList(var0.length);

            for (int var4 = 0; var4 < var0.length; var4++) {
               String var5 = var0[var4];
               if (var4 < var1 || var4 >= var2) {
                  var3.add(var5);
               }
            }

            return var3.toArray(new String[var3.size()]);
         }
      } else {
         return var0;
      }
   }

   public static boolean equalsNullSafe(Object var0, Object var1) {
      if (var0 == var1) {
         return true;
      } else {
         return var0 != null && var0.equals(var1) ? true : var1 != null && var1.equals(var0);
      }
   }

   private static int indexOfChar(StringBuilder var0, char var1) {
      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == var1) {
            return var2;
         }
      }

      return -1;
   }

   public static boolean isBlank(String var0) {
      return var0 == null ? true : var0.trim().length() <= 0;
   }

   public static boolean wildcardMatchTwoChars(String var0, String var1, char var2, char var3) {
      if (var1 != null && var0 != null) {
         if (var1.indexOf(var2) < 0) {
            return var1.indexOf(var3) < 0 ? var1.equals(var0) : matchesWithWildcardChar(var0, var1, var3);
         } else {
            ArrayList var4 = new ArrayList();
            String var5 = var2 + "";
            if (var1.startsWith(var5)) {
               var4.add("");
            }

            StringTokenizer var6 = new StringTokenizer(var1, var5);

            while (var6.hasMoreElements()) {
               var4.add(var6.nextToken());
            }

            if (var1.endsWith(var5)) {
               var4.add("");
            }

            String var7 = (String)var4.get(0);
            if (!startsWithWildcard(var0, var7, var3)) {
               return false;
            } else {
               String var8 = (String)var4.get(var4.size() - 1);
               if (!endsWithWildcard(var0, var8, var3)) {
                  return false;
               } else {
                  int var9 = 0;

                  for (int var10 = 0; var10 < var4.size(); var10++) {
                     String var11 = (String)var4.get(var10);
                     if (var11.length() > 0) {
                        int var12 = indexOfWithWildcard(var0, var11, var9, var3);
                        if (var12 < 0) {
                           return false;
                        }

                        var9 = var12 + var11.length();
                     }
                  }

                  return true;
               }
            }
         }
      } else {
         return var1 == var0;
      }
   }

   public static boolean equalsTrimmed(String var0, String var1) {
      if (var0 != null) {
         var0 = var0.trim();
      }

      if (var1 != null) {
         var1 = var1.trim();
      }

      return equalsNullSafe(var0, var1);
   }

   private static boolean endsWithWildcard(String var0, String var1, char var2) {
      if (var0 != null && var1 != null) {
         if (var0.length() < var1.length()) {
            return false;
         } else {
            String var3 = var0.substring(var0.length() - var1.length(), var0.length());
            return matchesWithWildcardChar(var3, var1, var2);
         }
      } else {
         return var0 == var1;
      }
   }

   public static boolean startsWithAny(String var0, String[] var1) {
      if (var0 == null) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            String var3 = var1[var2];
            if (var0.startsWith(var3)) {
               return true;
            }
         }

         return false;
      }
   }

   public static String replaceChar(String var0, char var1, char var2) {
      StringBuilder var3 = new StringBuilder(var0);

      for (int var4 = 0; var4 < var3.length(); var4++) {
         char var5 = var3.charAt(var4);
         if (var5 == var1) {
            var3.setCharAt(var4, var2);
         }
      }

      return var3.toString();
   }

   public static String replaceAll(String var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = 0;

      int var5;
      do {
         var5 = var4;
         var4 = var0.indexOf(var1, var4);
         if (var4 >= 0) {
            var3.append(var0.substring(var5, var4));
            var3.append(var2);
            var4 += var1.length();
         }
      } while (var4 >= 0);

      var3.append(var0.substring(var5));
      return var3.toString();
   }

   public static String removeSuffix(String var0, String var1) {
      if (var0 != null && var1 != null) {
         if (var0.endsWith(var1)) {
            var0 = var0.substring(0, var0.length() - var1.length());
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static String appendMissing(String var0, String var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         if (var0.indexOf(var1.charAt(var2)) < 0) {
            var0 = var0 + var1.charAt(var2);
         }
      }

      return var0;
   }

   public static String trimRight(String var0, String var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length();

         int var3;
         for (var3 = var2; var3 > 0; var3--) {
            char var4 = var0.charAt(var3 - 1);
            if (var1.indexOf(var4) < 0) {
               break;
            }
         }

         return var3 == var2 ? var0 : var0.substring(0, var3);
      } else {
         return var0;
      }
   }

   public static boolean isNotBlank(String var0) {
      return !isBlank(var0);
   }

   public static String trimLeft(String var0, String var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length();

         for (int var3 = 0; var3 < var2; var3++) {
            char var4 = var0.charAt(var3);
            if (var1.indexOf(var4) < 0) {
               return var0.substring(var3);
            }
         }

         return "";
      } else {
         return var0;
      }
   }

   public static String replaceFirst(String var0, String[] var1, String[] var2) {
      if (var1.length != var2.length) {
         throw new IllegalArgumentException("Search and replace string arrays have different lengths: findStrs=" + var1.length + ", substStrs=" + var2.length);
      } else {
         StringBuilder var3 = new StringBuilder();

         for (int var4 = 0; var4 < var1.length; var4++) {
            String var5 = var1[var4];
            if (var5.length() > 0) {
               char var6 = var5.charAt(0);
               if (indexOfChar(var3, var6) < 0) {
                  var3.append(var6);
               }
            }
         }

         String var10 = var3.toString();
         StringBuilder var11 = new StringBuilder();
         int var12 = 0;

         while (var12 < var0.length()) {
            boolean var7 = false;
            char var8 = var0.charAt(var12);
            if (var10.indexOf(var8) >= 0) {
               for (int var9 = 0; var9 < var1.length; var9++) {
                  if (var0.startsWith(var1[var9], var12)) {
                     var11.append(var2[var9]);
                     var7 = true;
                     var12 += var1[var9].length();
                     break;
                  }
               }
            }

            if (!var7) {
               var11.append(var0.charAt(var12));
               var12++;
            }
         }

         return var11.toString();
      }
   }

   public static String substringBetween(String var0, String var1, String var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.indexOf(var1);
         if (var3 < 0) {
            return null;
         } else {
            int var4 = var0.indexOf(var2, var3);
            return var4 < 0 ? null : var0.substring(var3, var4 + var2.length());
         }
      } else {
         return null;
      }
   }

   public static String replaceSingle(String var0, String var1, String var2) {
      return replaceFirstMatch(var0, new String[]{var1}, new String[]{var2});
   }

   public static String trim(String var0, String var1) {
      if (var0 != null && var1 != null) {
         var0 = trimLeft(var0, var1);
         return trimRight(var0, var1);
      } else {
         return var0;
      }
   }

   public static boolean matchesAnyWithWildcard(String var0, String[] var1, char var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         String var4 = var1[var3];
         if (equalsWithWildcard(var0, var4, var2)) {
            return true;
         }
      }

      return false;
   }

   public static String replaceIfStartsWith(String var0, String var1, String var2) {
      if (var0 == null || var1 == null) {
         return var0;
      } else if (!var0.startsWith(var1)) {
         return var0;
      } else {
         if (var2 == null) {
            var2 = "";
         }

         var0 = var0.substring(var1.length());
         return var2 + var0;
      }
   }

   private static boolean charInString(char var0, String var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         if (var1.charAt(var2) == var0) {
            return true;
         }
      }

      return false;
   }

   public static int indexStartsWith(String[] var0, String var1) {
      if (var0 != null && var1 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            String var3 = var0[var2];
            if (var3.startsWith(var1)) {
               return var2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static String removePrefixes(String var0, String[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length();

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            var0 = removeSuffix(var0, var4);
            if (var0.length() != var2) {
               break;
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static String nextIncrement(String var0) {
      int var1 = parseIntOrDefault(var0, -1);
      if (var1 == -1) {
         return "";
      } else {
         String var2 = ++var1 + "";
         return var2.length() > var0.length() ? "" : padLeft(var1 + "", var0.length(), '0');
      }
   }

   public static String ensureEndSuffix(String var0, String var1) {
      if (var0 != null && var1 != null) {
         return var0.endsWith(var1) ? var0 : var0 + var1;
      } else {
         return var0;
      }
   }

   private static int indexOfWithWildcard(String var0, String var1, int var2, char var3) {
      if (var0 != null && var1 != null) {
         if (var2 >= 0 && var2 <= var0.length()) {
            if (var0.length() < var2 + var1.length()) {
               return -1;
            } else {
               for (int var4 = var2; var4 + var1.length() <= var0.length(); var4++) {
                  String var5 = var0.substring(var4, var4 + var1.length());
                  if (matchesWithWildcardChar(var5, var1, var3)) {
                     return var4;
                  }
               }

               return -1;
            }
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean equalsWithWildcard(String var0, String var1, char var2) {
      if (var1 != null && var0 != null) {
         if (var1.indexOf(var2) < 0) {
            return var1.equals(var0);
         } else {
            ArrayList var3 = new ArrayList();
            String var4 = var2 + "";
            if (var1.startsWith(var4)) {
               var3.add("");
            }

            StringTokenizer var5 = new StringTokenizer(var1, var4);

            while (var5.hasMoreElements()) {
               var3.add(var5.nextToken());
            }

            if (var1.endsWith(var4)) {
               var3.add("");
            }

            String var6 = (String)var3.get(0);
            if (!var0.startsWith(var6)) {
               return false;
            } else {
               String var7 = (String)var3.get(var3.size() - 1);
               if (!var0.endsWith(var7)) {
                  return false;
               } else {
                  int var8 = 0;

                  for (int var9 = 0; var9 < var3.size(); var9++) {
                     String var10 = (String)var3.get(var9);
                     if (var10.length() > 0) {
                        int var11 = var0.indexOf(var10, var8);
                        if (var11 < 0) {
                           return false;
                        }

                        var8 = var11 + var10.length();
                     }
                  }

                  return true;
               }
            }
         }
      } else {
         return var1 == var0;
      }
   }

   public static int indexEndsWith(String[] var0, String var1) {
      if (var0 != null && var1 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            String var3 = var0[var2];
            if (var3.endsWith(var1)) {
               return var2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static String removeSuffixes(String var0, String[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length();

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            var0 = removePrefix(var0, var4);
            if (var0.length() != var2) {
               break;
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static boolean startsWithWildcard(String var0, String var1, char var2) {
      if (var0 != null && var1 != null) {
         if (var0.length() < var1.length()) {
            return false;
         } else {
            String var3 = var0.substring(0, var1.length());
            return matchesWithWildcardChar(var3, var1, var2);
         }
      } else {
         return var0 == var1;
      }
   }
}
