package catlavan.lib.fabric;

import java.util.function.Consumer;
import sg.до;

public abstract class FabricEventListener implements Consumer {
   Object handler;
   до phase;

   public final Object getHandler() {
      return this.handler;
   }

   public void registerForPhase(до var1, Object var2) {
      this.register(var2);
   }

   public abstract void register(Object var1);

   public static void initDefaultPhase() {
      phase = до.fromNamespaceAndPath("fabric", "default");
   }

   public void addPhaseOrdering(до var1, до var2) {
   }
}
