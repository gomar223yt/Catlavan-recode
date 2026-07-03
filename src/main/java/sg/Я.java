package sg;

import java.util.Optional;

public class Я {
   Optional field_238336_a_;

   public static String func_244782_a(эГ var0) {
      StringBuilder var1 = new StringBuilder();
      func_238343_a_(var0, 衣8.EMPTY, (var1x, var2, var3) -> {
         var1.appendCodePoint(var3);
         return true;
      });
      return var1.toString();
   }

   public static boolean func_238343_a_(эГ var0, 衣8 var1, хА var2) {
      return !var0.getComponentWithStyle((var1x, var2x) -> func_238339_a_(var2x, 0, var1x, var2) ? Optional.empty() : field_238336_a_, var1).isPresent();
   }

   public static void во() {
      field_238336_a_ = Optional.of(фг.INSTANCE);
   }

   public static boolean func_238339_a_(String var0, int var1, 衣8 var2, хА var3) {
      return func_238340_a_(var0, var1, var2, var2, var3);
   }

   public static boolean func_238346_c_(String var0, 衣8 var1, хА var2) {
      return func_238339_a_(var0, 0, var1, var2);
   }

   public static boolean func_238341_a_(String var0, 衣8 var1, хА var2) {
      int var3 = var0.length();

      for (int var4 = 0; var4 < var3; var4++) {
         char var5 = var0.charAt(var4);
         if (Character.isHighSurrogate(var5)) {
            if (var4 + 1 >= var3) {
               if (!var2.accept(var4, var1, 65533)) {
                  return false;
               }
               break;
            }

            char var6 = var0.charAt(var4 + 1);
            if (Character.isLowSurrogate(var6)) {
               if (!var2.accept(var4, var1, Character.toCodePoint(var5, var6))) {
                  return false;
               }

               var4++;
            } else if (!var2.accept(var4, var1, 65533)) {
               return false;
            }
         } else if (!func_238344_a_(var1, var2, var4, var5)) {
            return false;
         }
      }

      return true;
   }

   public static boolean func_238340_a_(String var0, int var1, 衣8 var2, 衣8 var3, хА var4) {
      int var5 = var0.length();
      衣8 var6 = var2;

      for (int var7 = var1; var7 < var5; var7++) {
         char var8 = var0.charAt(var7);
         if (var8 == 167) {
            if (var7 + 1 >= var5) {
               break;
            }

            char var9 = var0.charAt(var7 + 1);
            ж诶 var10 = ж诶.fromFormattingCode(var9);
            if (var10 != null) {
               var6 = var10 == ж诶.RESET ? var3 : var6.forceFormatting(var10);
            }

            var7++;
         } else if (Character.isHighSurrogate(var8)) {
            if (var7 + 1 >= var5) {
               if (!var4.accept(var7, var6, 65533)) {
                  return false;
               }
               break;
            }

            char var11 = var0.charAt(var7 + 1);
            if (Character.isLowSurrogate(var11)) {
               if (!var4.accept(var7, var6, Character.toCodePoint(var8, var11))) {
                  return false;
               }

               var7++;
            } else if (!var4.accept(var7, var6, 65533)) {
               return false;
            }
         } else if (!func_238344_a_(var6, var4, var7, var8)) {
            return false;
         }
      }

      return true;
   }

   public static String func_238338_a_(String var0) {
      StringBuilder var1 = new StringBuilder();
      func_238341_a_(var0, 衣8.EMPTY, (var1x, var2, var3) -> {
         var1.appendCodePoint(var3);
         return true;
      });
      return var1.toString();
   }

   private static boolean func_238344_a_(衣8 var0, хА var1, int var2, char var3) {
      return Character.isSurrogate(var3) ? var1.accept(var2, var0, 65533) : var1.accept(var2, var0, var3);
   }

   public static boolean func_238345_b_(String var0, 衣8 var1, хА var2) {
      int var3 = var0.length();

      for (int var4 = var3 - 1; var4 >= 0; var4--) {
         char var5 = var0.charAt(var4);
         if (Character.isLowSurrogate(var5)) {
            if (var4 - 1 < 0) {
               if (!var2.accept(0, var1, 65533)) {
                  return false;
               }
               break;
            }

            char var6 = var0.charAt(var4 - 1);
            if (Character.isHighSurrogate(var6)) {
               if (!var2.accept(--var4, var1, Character.toCodePoint(var6, var5))) {
                  return false;
               }
            } else if (!var2.accept(var4, var1, 65533)) {
               return false;
            }
         } else if (!func_238344_a_(var1, var2, var4, var5)) {
            return false;
         }
      }

      return true;
   }
}
