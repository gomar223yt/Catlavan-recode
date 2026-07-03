package sg;

import catlavan.render.RenderSystem;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWMonitorCallback;
import org.lwjgl.glfw.GLFWMonitorCallbackI;

public class ЪО implements эТ {
   Long2ObjectMap monitorsById = new Long2ObjectOpenHashMap();
   эТ monitorFactory;

   public void close() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GLFWMonitorCallback var1 = GLFW.glfwSetMonitorCallback((GLFWMonitorCallbackI)null);
      if (var1 != null) {
         var1.free();
      }
   }

   public static int clamp(int var0, int var1, int var2) {
      if (var0 < var1) {
         return var1;
      } else {
         return var0 > var2 ? var2 : var0;
      }
   }

   public ЪО(эТ var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      this.monitorFactory = var1;
      GLFW.glfwSetMonitorCallback(this::onMonitorUpdate);
      PointerBuffer var2 = GLFW.glfwGetMonitors();
      if (var2 != null) {
         for (int var3 = 0; var3 < var2.limit(); var3++) {
            long var4 = var2.get(var3);
            this.monitorsById.put(var4, var1.createMonitor(var4));
         }
      }
   }

   private void onMonitorUpdate(long var1, int var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var3 == 262145) {
         this.monitorsById.put(var1, this.monitorFactory.createMonitor(var1));
      } else if (var3 == 262146) {
         this.monitorsById.remove(var1);
      }
   }

   public 6ф getMonitor(пЪ var1) {
      long var2 = GLFW.glfwGetWindowMonitor(var1.getHandle());
      if (var2 != 0L) {
         return this.getMonitor(var2);
      } else {
         int var4 = var1.getWindowX();
         int var5 = var4 + var1.getWidth();
         int var6 = var1.getWindowY();
         int var7 = var6 + var1.getHeight();
         int var8 = -1;
         6ф var9 = null;
         ObjectIterator var10 = this.monitorsById.values().iterator();

         while (var10.hasNext()) {
            6ф var11 = (6ф)var10.next();
            int var12 = var11.getVirtualPosX();
            int var13 = var12 + var11.getDefaultVideoMode().getWidth();
            int var14 = var11.getVirtualPosY();
            int var15 = var14 + var11.getDefaultVideoMode().getHeight();
            int var16 = clamp(var4, var12, var13);
            int var17 = clamp(var5, var12, var13);
            int var18 = clamp(var6, var14, var15);
            int var19 = clamp(var7, var14, var15);
            int var20 = Math.max(0, var17 - var16);
            int var21 = Math.max(0, var19 - var18);
            int var22 = var20 * var21;
            if (var22 > var8) {
               var9 = var11;
               var8 = var22;
            }
         }

         return var9;
      }
   }

   public 6ф getMonitor(long var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      return (6ф)this.monitorsById.get(var1);
   }
}
