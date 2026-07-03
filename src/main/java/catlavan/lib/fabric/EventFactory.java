package catlavan.lib.fabric;

import com.google.common.collect.MapMaker;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import sg.до;

public final class EventFactory implements Consumer {
   static Set allEvents;

   public static void checkPhases(до[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         for (int var2 = var1 + 1; var2 < var0.length; var2++) {
            if (var0[var1].equals(var0[var2])) {
               throw new IllegalArgumentException("Duplicate event phase: " + var0[var1]);
            }
         }
      }
   }

   private EventFactory() {
   }

   public static void invalidateAll() {
      allEvents.forEach(EventImpl::rebuildInvoker0);
   }

   public static void requireDefaultPhase(до[] var0) {
      for (до var4 : var0) {
         if (var4.equals(FabricEventListener.phase)) {
            return;
         }
      }

      throw new IllegalArgumentException("The event phases must contain Event.DEFAULT_PHASE.");
   }

   public static FabricEventListener create(Class var0, Function var1) {
      EventImpl var2 = new EventImpl(var0, var1);
      allEvents.add(var2);
      return var2;
   }

   public static void init() {
      allEvents = Collections.newSetFromMap(new MapMaker().weakKeys().makeMap());
   }

   private static Object buildEmptyInvoker(Class var0, Function var1) {
      Method var2 = null;

      for (Method var6 : var0.getMethods()) {
         if ((var6.getModifiers() & 2050) == 0) {
            if (var2 != null) {
               throw new IllegalStateException("Multiple virtual methods in " + var0 + "; cannot build empty invoker!");
            }

            var2 = var6;
         }
      }

      if (var2 == null) {
         throw new IllegalStateException("No virtual methods in " + var0 + "; cannot build empty invoker!");
      } else {
         Object var9 = null;
         MethodHandle var10 = MethodHandles.lookup().unreflect(var2);
         MethodType var12 = var10.type().dropParameterTypes(0, 1);
         if (var12.returnType() != void.class) {
            MethodType var13 = MethodType.genericMethodType(var12.parameterCount())
               .changeReturnType(var12.returnType())
               .insertParameterTypes(0, var10.type().parameterType(0));
            MethodHandle var7 = MethodHandles.explicitCastArguments(var10, var13);
            Object[] var8 = new Object[var10.type().parameterCount()];
            var8[0] = var1.apply((Object[])Array.newInstance(var0, 0));
            var9 = var7.invokeWithArguments(var8);
         }

         var10 = (MethodHandle)var9;
         return Proxy.newProxyInstance(EventFactory.class.getClassLoader(), new Class[]{var0}, (var1x, var2x, var3) -> var10);
      }
   }
}
