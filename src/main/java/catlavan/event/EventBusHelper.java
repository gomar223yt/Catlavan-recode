package catlavan.event;

import catlavan.lib.fabric.EventFactory;
import catlavan.lib.fabric.FabricEventListener;
import java.util.function.Consumer;
import java.util.function.Function;
import sg.до;

public final class EventBusHelper implements Consumer {
   public static FabricEventListener register(Class var0, Function var1) {
      return EventFactory.create(var0, var1);
   }

   public static boolean isDebug() {
      return false;
   }

   private EventBusHelper() {
   }

   public static FabricEventListener registerWithDefault(Class var0, Object var1, Function var2) {
      return register(var0, var2x -> {
         if (var2x.length == 0) {
            return var1;
         } else {
            return var2x.length == 1 ? var2x[0] : var2.apply(var2x);
         }
      });
   }

   public static FabricEventListener registerWithPhases(Class var0, Function var1, до... var2) {
      EventFactory.requireDefaultPhase(var2);
      EventFactory.checkPhases(var2);
      FabricEventListener var3 = register(var0, var1);

      for (int var4 = 1; var4 < var2.length; var4++) {
         var3.addPhaseOrdering(var2[var4 - 1], var2[var4]);
      }

      return var3;
   }

   public static String getClassName(Object var0) {
      return var0.getClass().getName();
   }

   public static void clearListeners() {
      EventFactory.invalidateAll();
   }
}
