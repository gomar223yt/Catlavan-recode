package catlavan.render;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import sg.Аж;
import sg.В诶;

public class RenderStateCache implements Function, UnaryOperator {
   В诶[] cachedStates;
   static boolean cachingEnabled = false;

   private static void method4939(В诶 var0, int var1) {
      В诶 var2 = cachedStates[var1];
      if (var2 != null) {
         var2.clearRenderState();
      }

      cachedStates[var1] = var0;
   }

   public static void setupStates(List var0) {
      if (cachingEnabled) {
         setupStatesWithCache(var0);
      } else {
         for (int var1 = 0; var1 < var0.size(); var1++) {
            В诶 var2 = (В诶)var0.get(var1);
            var2.setupRenderState();
         }
      }
   }

   public static void clearAllStates() {
      if (cachingEnabled) {
         cachingEnabled = false;

         for (int var0 = 0; var0 < cachedStates.length; var0++) {
            В诶 var1 = cachedStates[var0];
            if (var1 != null) {
               var1.clearRenderState();
            }
         }

         Arrays.fill(cachedStates, null);
      }
   }

   public static void clearStates(List var0) {
      if (cachingEnabled) {
         clearStatesWithCache(var0);
      } else {
         for (int var1 = 0; var1 < var0.size(); var1++) {
            В诶 var2 = (В诶)var0.get(var1);
            var2.clearRenderState();
         }
      }
   }

   private static void clearStateAt(В诶 var0, int var1) {
      В诶 var2 = cachedStates[var1];
      if (var2 != null) {
         if (var0 == var2) {
            cachedStates[var1] = null;
            return;
         }

         var2.clearRenderState();
         cachedStates[var1] = null;
      }

      var0.setupRenderState();
   }

   private static void setupStatesWithCache(List var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         В诶 var2 = (В诶)var0.get(var1);
         clearStateAt(var2, var1);
      }
   }

   private static void clearStatesWithCache(List var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         В诶 var2 = (В诶)var0.get(var1);
         method4939(var2, var1);
      }
   }

   public static void enableCaching() {
      if (!cachingEnabled) {
         cachingEnabled = true;
         Arrays.fill(cachedStates, null);
      }
   }

   public static void initCache() {
      cachedStates = new В诶[Аж.getCountRenderStates()];
   }
}
