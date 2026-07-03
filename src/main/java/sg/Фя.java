package sg;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface Фя extends Predicate {
   static CompletableFuture suggest(Stream var0, SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      var0.filter(var1x -> func_237256_a_(var2, var1x.toLowerCase(Locale.ROOT))).forEach(var1::suggest);
      return var1.buildFuture();
   }

   static CompletableFuture func_212476_a(Stream var0, SuggestionsBuilder var1) {
      return suggestIterable(var0::iterator, var1);
   }

   static void func_210511_a(Iterable var0, String var1, String var2, Function var3, Consumer var4) {
      if (var1.isEmpty()) {
         var0.forEach(var4);
      } else {
         String var5 = Strings.commonPrefix(var1, var2);
         if (!var5.isEmpty()) {
            String var6 = var1.substring(var5.length());
            func_210512_a(var0, var6, var3, var4);
         }
      }
   }

   static CompletableFuture suggest(String[] var0, SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);

      for (String var6 : var0) {
         if (func_237256_a_(var2, var6.toLowerCase(Locale.ROOT))) {
            var1.suggest(var6);
         }
      }

      return var1.buildFuture();
   }

   static boolean func_237256_a_(String var0, String var1) {
      for (int var3 = 0; !var1.startsWith(var0, var3); var3++) {
         var3 = var1.indexOf(95, var3);
         if (var3 < 0) {
            return false;
         }
      }

      return true;
   }

   static void func_210512_a(Iterable var0, String var1, Function var2, Consumer var3) {
      boolean var4 = var1.indexOf(58) > -1;

      for (Object var6 : var0) {
         до var7 = (до)var2.apply(var6);
         if (var4) {
            String var8 = var7.toString();
            if (func_237256_a_(var1, var8)) {
               var3.accept(var6);
            }
         } else if (func_237256_a_(var1, var7.getNamespace()) || var7.getNamespace().equals("minecraft") && func_237256_a_(var1, var7.getPath())) {
            var3.accept(var6);
         }
      }
   }

   default Collection func_217294_q() {
      return Collections.singleton(пН.DEFAULT_GLOBAL);
   }

   static CompletableFuture func_210514_a(Iterable var0, SuggestionsBuilder var1, Function var2, Function var3) {
      String var4 = var1.getRemaining().toLowerCase(Locale.ROOT);
      func_210512_a(var0, var4, var2, var3x -> var1.suggest(((до)var2.apply(var3x)).toString(), (Message)var3.apply(var3x)));
      return var1.buildFuture();
   }

   Collection getPlayerNames();

   static CompletableFuture func_211269_a(String var0, Collection var1, SuggestionsBuilder var2, Predicate var3) {
      ArrayList var4 = Lists.newArrayList();
      if (Strings.isNullOrEmpty(var0)) {
         for (пН var6 : var1) {
            String var7 = var6.x + " " + var6.z;
            if (var3.test(var7)) {
               var4.add(var6.x);
               var4.add(var7);
            }
         }
      } else {
         String[] var9 = var0.split(" ");
         if (var9.length == 1) {
            for (пН var11 : var1) {
               String var8 = var9[0] + " " + var11.z;
               if (var3.test(var8)) {
                  var4.add(var8);
               }
            }
         }
      }

      return suggest(var4, var2);
   }

   default Collection func_217293_r() {
      return Collections.singleton(пН.DEFAULT_GLOBAL);
   }

   п1 func_241861_q();

   Set func_230390_p_();

   Stream getRecipeResourceLocations();

   static CompletableFuture func_209000_a(String var0, Collection var1, SuggestionsBuilder var2, Predicate var3) {
      ArrayList var4 = Lists.newArrayList();
      if (Strings.isNullOrEmpty(var0)) {
         for (пН var6 : var1) {
            String var7 = var6.x + " " + var6.y + " " + var6.z;
            if (var3.test(var7)) {
               var4.add(var6.x);
               var4.add(var6.x + " " + var6.y);
               var4.add(var7);
            }
         }
      } else {
         String[] var9 = var0.split(" ");
         if (var9.length == 1) {
            for (пН var12 : var1) {
               String var8 = var9[0] + " " + var12.y + " " + var12.z;
               if (var3.test(var8)) {
                  var4.add(var9[0] + " " + var12.y);
                  var4.add(var8);
               }
            }
         } else if (var9.length == 2) {
            for (пН var13 : var1) {
               String var14 = var9[0] + " " + var9[1] + " " + var13.z;
               if (var3.test(var14)) {
                  var4.add(var14);
               }
            }
         }
      }

      return suggest(var4, var2);
   }

   Collection getTeamNames();

   static CompletableFuture suggestIterable(Iterable var0, SuggestionsBuilder var1, String var2) {
      String var3 = var1.getRemaining().toLowerCase(Locale.ROOT);
      func_210511_a(var0, var3, var2, var0x -> var0x, var2x -> var1.suggest(var2 + var2x));
      return var1.buildFuture();
   }

   static CompletableFuture suggest(Iterable var0, SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);

      for (String var4 : var0) {
         if (func_237256_a_(var2, var4.toLowerCase(Locale.ROOT))) {
            var1.suggest(var4);
         }
      }

      return var1.buildFuture();
   }

   static CompletableFuture func_201725_a(Stream var0, SuggestionsBuilder var1, Function var2, Function var3) {
      return func_210514_a(var0::iterator, var1, var2, var3);
   }

   static CompletableFuture suggestIterable(Iterable var0, SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      func_210512_a(var0, var2, var0x -> var0x, var1x -> var1.suggest(var1x.toString()));
      return var1.buildFuture();
   }

   default Collection getTargetedEntity() {
      return Collections.emptyList();
   }

   boolean hasPermissionLevel(int var1);

   Collection getSoundResourceLocations();

   CompletableFuture getSuggestionsFromServer(CommandContext var1, SuggestionsBuilder var2);
}
