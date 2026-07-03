package sg;

import catlavan.util.GlfwUtil;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Supplier;
import org.lwjgl.system.Pointer;

public class ыУ implements Supplier {
   static MethodHandle HANDLE;

   public static void untrack(Pointer var0) {
      untrack(var0.address());
   }

   public static void untrack(long var0) {
      if (HANDLE != null) {
         HANDLE.invoke((long)var0);
      }
   }

   public static void Тж() {
      HANDLE = (MethodHandle)GlfwUtil.supplyValue(() -> {
         Lookup var0 = MethodHandles.lookup();
         Class var1 = Class.forName("org.lwjgl.system.MemoryManage$DebugAllocator");
         Method var2 = var1.getDeclaredMethod("untrack", long.class);
         var2.setAccessible(true);
         Field var3 = Class.forName("org.lwjgl.system.MemoryUtil$LazyInit").getDeclaredField("ALLOCATOR");
         var3.setAccessible(true);
         Object var4 = var3.get(null);
         return var1.isInstance(var4) ? var0.unreflect(var2) : null;
      });
   }
}
