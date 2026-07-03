package catlavan.lib.fabric;

import catlavan.util.StringBuilderFunctionNode;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import sg.до;
import sg.ъЖ;

class EventImpl extends FabricEventListener implements Consumer {
   Function invokerFactory;
   Object[] listeners;
   Object invoker;
   static до DEFAULT_PHASE;
   Object lock = new Object();
   List phases;
   Map phaseMap = new LinkedHashMap();

   void rebuildInvoker0() {
      this.invoker = this.invokerFactory.apply(this.listeners);
   }

   @Override
   public void register(Object var1) {
      this.registerForPhase(DEFAULT_PHASE, var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void registerForPhase(до var1, Object var2) {
      Objects.requireNonNull(var1, "Tried to register a listener for a null phase!");
      Objects.requireNonNull(var2, "Tried to register a null listener!");
      Object var3 = this.lock;
      synchronized (this.lock){} // $VF: monitorenter 
      this.getOrCreatePhase(var1, true).addArg(var2);
      this.rebuildInvoker(this.listeners.length + 1);
      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void addPhaseOrdering(до var1, до var2) {
      Objects.requireNonNull(var1, "Tried to add an ordering for a null phase.");
      Objects.requireNonNull(var2, "Tried to add an ordering for a null phase.");
      if (var1.equals(var2)) {
         throw new IllegalArgumentException("Tried to add a phase that depends on itself.");
      } else {
         Object var3 = this.lock;
         synchronized (this.lock){} // $VF: monitorenter 
         StringBuilderFunctionNode var4 = this.getOrCreatePhase(var1, false);
         StringBuilderFunctionNode var5 = this.getOrCreatePhase(var2, false);
         StringBuilderFunctionNode.linkNodes(var4, var5);
         ъЖ.4(this.phases, "event phases", Comparator.comparing(var0 -> var0.formatDescriptor));
         this.rebuildInvoker(this.listeners.length);
         // $VF: monitorexit
      }
   }

   private StringBuilderFunctionNode getOrCreatePhase(до var1, boolean var2) {
      StringBuilderFunctionNode var3 = (StringBuilderFunctionNode)this.phaseMap.get(var1);
      if (var3 == null) {
         var3 = new StringBuilderFunctionNode(var1, this.listeners.getClass().getComponentType());
         this.phaseMap.put(var1, var3);
         this.phases.add(var3);
         if (var2) {
            ъЖ.4(this.phases, "event phases", Comparator.comparing(var0 -> var0.formatDescriptor));
         }
      }

      return var3;
   }

   private void rebuildInvoker(int var1) {
      if (this.phases.size() == 1) {
         this.listeners = ((StringBuilderFunctionNode)this.phases.get(0)).args;
      } else {
         Object[] var2 = (Object[])Array.newInstance(this.listeners.getClass().getComponentType(), var1);
         int var3 = 0;

         for (StringBuilderFunctionNode var5 : this.phases) {
            int var6 = var5.args.length;
            System.arraycopy(var5.args, 0, var2, var3, var6);
            var3 += var6;
         }

         this.listeners = var2;
      }

      this.rebuildInvoker0();
   }

   EventImpl(Class var1, Function var2) {
      this.phases = new ArrayList();
      this.invokerFactory = var2;
      this.listeners = (Object[])Array.newInstance(var1, 0);
      this.rebuildInvoker0();
   }
}
