package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Version;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLCapabilities;
import oshi.SystemInfo;
import oshi.hardware.Processor;
import sg.ЖБ;
import sg.Я3;
import sg.лМ;
import sg.нэ;
import sg.пЪ;

public class GlfwUtil implements Consumer {
   Logger LOGGER;
   static String framebufferInfo = "Using framebuffer using OpenGL 3.0";
   static String processorInfo = "16x AMD Ryzen 7 4800H with Radeon Graphics ";
   Map glErrorMessages;

   public static boolean isRunningOnDedicatedServer() {
      return !Config.isAntiAlias();
   }

   public static LongSupplier initGlfw() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      пЪ.checkGlfwError((var0x, var1x) -> {
         throw new IllegalStateException(String.format("GLFW error before init: [0x%X]%s", var0x, var1x));
      });
      ArrayList var0 = Lists.newArrayList();
      GLFWErrorCallback var1 = GLFW.glfwSetErrorCallback((var1x, var2x) -> var0.add(String.format("GLFW error during init: [0x%X]%s", var1x, var2x)));
      if (!GLFW.glfwInit()) {
         throw new IllegalStateException("Failed to initialize GLFW, errors: " + Joiner.on(",").join(var0));
      } else {
         LongSupplier var2 = () -> (long)(GLFW.glfwGetTime() * 1.0E9);

         for (String var4 : var0) {
            LOGGER.error("GLFW error collected during initialization: {}", var4);
         }

         RenderSystem.setGLFWErrorCallback(var1);
         return var2;
      }
   }

   public static boolean windowShouldClose(пЪ var0) {
      return GLFW.glfwWindowShouldClose(var0.getHandle());
   }

   public static void method9322(int var0, boolean var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      GLCapabilities var2 = GL.getCapabilities();
      framebufferInfo = "Using framebuffer using " + GlStateManager.initCapabilities(var2);
      Processor[] var3 = new SystemInfo().getHardware().getProcessors();
      processorInfo = String.format("%dx %s", var3.length, var3[0]).replaceAll("\\s+", " ");
      нэ.setDebugVerbosity(var0, var1);
   }

   public static boolean isRenderingEnabled() {
      return true;
   }

   public static Object supplyValue(Supplier var0) {
      return var0.get();
   }

   public static String getLwjglVersion() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      return Version.getVersion();
   }

   public static String getProcessorInfo() {
      return processorInfo == null ? "<unknown>" : processorInfo;
   }

   public static String getGlContextInfo() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GLFW.glfwGetCurrentContext() == 0L
         ? "NO CONTEXT"
         : GlStateManager.getString(7937) + " GL version " + GlStateManager.getString(7938) + ", " + GlStateManager.getString(7936);
   }

   public static void renderDebugAxes(int var0, boolean var1, boolean var2, boolean var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GlStateManager.unbindTexture();
      GlStateManager.depthMask(false);
      Я3 var4 = RenderSystem.getTesselator();
      ЖБ var5 = var4.getBuffer();
      GL11.glLineWidth(4.0F);
      var5.begin(1, лМ.POSITION_COLOR);
      if (var1) {
         var5.pos(0.0, 0.0, 0.0).color(0, 0, 0, 255).endVertex();
         var5.pos((double)var0, 0.0, 0.0).color(0, 0, 0, 255).endVertex();
      }

      if (var2) {
         var5.pos(0.0, 0.0, 0.0).color(0, 0, 0, 255).endVertex();
         var5.pos(0.0, (double)var0, 0.0).color(0, 0, 0, 255).endVertex();
      }

      if (var3) {
         var5.pos(0.0, 0.0, 0.0).color(0, 0, 0, 255).endVertex();
         var5.pos(0.0, 0.0, (double)var0).color(0, 0, 0, 255).endVertex();
      }

      var4.draw();
      GL11.glLineWidth(2.0F);
      var5.begin(1, лМ.POSITION_COLOR);
      if (var1) {
         var5.pos(0.0, 0.0, 0.0).color(255, 0, 0, 255).endVertex();
         var5.pos((double)var0, 0.0, 0.0).color(255, 0, 0, 255).endVertex();
      }

      if (var2) {
         var5.pos(0.0, 0.0, 0.0).color(0, 255, 0, 255).endVertex();
         var5.pos(0.0, (double)var0, 0.0).color(0, 255, 0, 255).endVertex();
      }

      if (var3) {
         var5.pos(0.0, 0.0, 0.0).color(127, 127, 255, 255).endVertex();
         var5.pos(0.0, 0.0, (double)var0).color(127, 127, 255, 255).endVertex();
      }

      var4.draw();
      GL11.glLineWidth(1.0F);
      GlStateManager.depthMask(true);
      GlStateManager.loadTexture();
   }

   public static int getDisplayRefreshRate(пЪ var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      long var1 = GLFW.glfwGetWindowMonitor(var0.getHandle());
      if (var1 == 0L) {
         var1 = GLFW.glfwGetPrimaryMonitor();
      }

      GLFWVidMode var3 = var1 == 0L ? null : GLFW.glfwGetVideoMode(var1);
      return var3 == null ? 0 : var3.refreshRate();
   }

   public static String getGlErrorString(int var0) {
      return (String)glErrorMessages.get(var0);
   }

   public static String getFramebufferInfo() {
      return framebufferInfo;
   }

   public static void init() {
      LOGGER = LogManager.getLogger();
      framebufferInfo = "";
      glErrorMessages = (Map)applyConsumer(Maps.newHashMap(), var0 -> {
         var0.put(0, "No error");
         var0.put(1280, "Enum parameter is invalid for this function");
         var0.put(1281, "Parameter is invalid for this function");
         var0.put(1282, "Current state is invalid for this function");
         var0.put(1283, "Stack overflow");
         var0.put(1284, "Stack underflow");
         var0.put(1285, "Out of memory");
         var0.put(1286, "Operation on incomplete framebuffer");
         var0.put(1286, "Operation on incomplete framebuffer");
      });
   }

   public static void setGlfwErrorCallback(GLFWErrorCallbackI var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      GLFWErrorCallback var1 = GLFW.glfwSetErrorCallback(var0);
      if (var1 != null) {
         var1.free();
      }
   }

   public static Object applyConsumer(Object var0, Consumer var1) {
      var1.accept(var0);
      return var0;
   }

   public static void applyNvFogDistance() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (GL.getCapabilities().GL_NV_fog_distance) {
         if (Config.isBetterGrassEnabled()) {
            GlStateManager.fogi(34138, 34139);
         }

         if (Config.isPortalParticles()) {
            GlStateManager.fogi(34138, 34140);
         }
      }
   }
}
