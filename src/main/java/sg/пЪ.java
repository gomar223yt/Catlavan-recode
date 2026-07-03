package sg;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import catlavan.render.RenderSystem;
import catlavan.util.GlfwUtil;
import catlavan.util.Reflector;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.Callbacks;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public final class пЪ implements AutoCloseable {
   long handle;
   int framebufferWidth;
   Logger LOGGER;
   String renderPhase;
   int framebufferHeight;
   Йм mc;
   GLFWErrorCallback loggingErrorCallback = GLFWErrorCallback.create(this::logGlError);
   boolean fullscreen;
   double guiScaleFactor;
   int scaledWidth;
   int height;
   int framerateLimit;
   boolean closed;
   int windowX;
   int windowY;
   ЪО monitorHandler;
   Optional videoMode;
   boolean lastFullscreen;
   int width;
   int prevWindowWidth;
   int prevWindowHeight;
   int prevWindowX;
   int prevWindowY;
   boolean vsync;
   boolean videoModeChanged;
   int scaledHeight;

   public void resizeFramebuffer(int var1, int var2) {
      this.onFramebufferSizeUpdate(this.handle, var1, var2);
   }

   public void logGlError(int var1, long var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      String var4 = MemoryUtil.memUTF8(var2);
      LOGGER.error("########## GL ERROR ##########");
      LOGGER.error("@ {}", this.renderPhase);
      LOGGER.error("{}: {}", var1, var4);
   }

   public int getFramebufferHeight() {
      return this.framebufferHeight;
   }

   private void toggleFullscreen(boolean var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      this.updateVideoMode();
      this.mc.updateWindowSize();
      this.setVsync(var1);
      this.flipFrame();
   }

   public void setLogOnGlError() {
      GLFWErrorCallback var1 = GLFW.glfwSetErrorCallback(this.loggingErrorCallback);
      if (var1 != null) {
         var1.free();
      }

      TextureUtils.registerReloadListeners();
   }

   public boolean isFullscreen() {
      return this.fullscreen;
   }

   public double getGuiScaleFactor() {
      return this.guiScaleFactor;
   }

   private void updateFramebufferSize() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      int[] var1 = new int[1];
      int[] var2 = new int[1];
      GLFW.glfwGetFramebufferSize(this.handle, var1, var2);
      this.framebufferWidth = var1[0];
      this.framebufferHeight = var2[0];
      if (this.framebufferHeight == 0 || this.framebufferWidth == 0) {
         аФ.INSTANCE.updateFBSize(var1x -> this.framebufferWidth = var1x, var1x -> this.framebufferHeight = var1x);
      }
   }

   public int getScaledWidth() {
      return this.scaledWidth;
   }

   public int getHeight() {
      return this.height;
   }

   public void setWindowIcon(InputStream var1, InputStream var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      MemoryStack var3 = MemoryStack.stackPush();
      if (var1 == null) {
         throw new FileNotFoundException("icons/icon_16x16.png");
      } else if (var2 == null) {
         throw new FileNotFoundException("icons/icon_32x32.png");
      } else {
         IntBuffer var4 = var3.mallocInt(1);
         IntBuffer var5 = var3.mallocInt(1);
         IntBuffer var6 = var3.mallocInt(1);
         Buffer var7 = GLFWImage.mallocStack(2, var3);
         ByteBuffer var8 = this.loadIcon(var1, var4, var5, var6);
         if (var8 == null) {
            throw new IllegalStateException("Could not load icon: " + STBImage.stbi_failure_reason());
         } else {
            var7.position(0);
            var7.width(var4.get(0));
            var7.height(var5.get(0));
            var7.pixels(var8);
            ByteBuffer var9 = this.loadIcon(var2, var4, var5, var6);
            if (var9 == null) {
               throw new IllegalStateException("Could not load icon: " + STBImage.stbi_failure_reason());
            } else {
               var7.position(1);
               var7.width(var4.get(0));
               var7.height(var5.get(0));
               var7.pixels(var9);
               var7.position(0);
               GLFW.glfwSetWindowIcon(this.handle, var7);
               STBImage.stbi_image_free(var8);
               STBImage.stbi_image_free(var9);
               if (var3 != null) {
                  var3.close();
               }
            }
         }
      }
   }

   private ByteBuffer loadIcon(InputStream var1, IntBuffer var2, IntBuffer var3, IntBuffer var4) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      java.nio.Buffer var5 = null;
      var5 = вO.readToBuffer(var1);
      var5.rewind();
      ByteBuffer var6 = STBImage.stbi_load_from_memory(var5, var2, var3, var4, 0);
      if (var5 != null) {
         MemoryUtil.memFree(var5);
      }

      return var6;
   }

   public void setFramerateLimit(int var1) {
      this.framerateLimit = var1;
   }

   public void setWindowTitle(String var1) {
      GLFW.glfwSetWindowTitle(this.handle, var1);
   }

   @Override
   public void close() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      this.closed = true;
      Callbacks.glfwFreeCallbacks(this.handle);
      this.loggingErrorCallback.close();
      GLFW.glfwDestroyWindow(this.handle);
      GLFW.glfwTerminate();
   }

   private void onWindowPosUpdate(long var1, int var3, int var4) {
      this.windowX = var3;
      this.windowY = var4;
   }

   public boolean shouldClose() {
      return GlfwUtil.windowShouldClose(this);
   }

   public boolean isClosed() {
      return this.closed;
   }

   public пЪ(Йм var1, ЪО var2, Бв var3, String var4, String var5) {
      this.renderPhase = "";
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      this.monitorHandler = var2;
      this.setThrowExceptionOnGlError();
      this.setRenderPhase("Pre startup");
      this.mc = var1;
      Optional var6 = кК.parseFromSettings(var4);
      if (var6.isPresent()) {
         this.videoMode = var6;
      } else if (var3.fullscreenWidth.isPresent() && var3.fullscreenHeight.isPresent()) {
         this.videoMode = Optional.of(new кК(var3.fullscreenWidth.getAsInt(), var3.fullscreenHeight.getAsInt(), 8, 8, 8, 60));
      } else {
         this.videoMode = Optional.empty();
      }

      this.lastFullscreen = this.fullscreen = var3.fullscreen;
      6ф var7 = var2.getMonitor(GLFW.glfwGetPrimaryMonitor());
      this.prevWindowWidth = this.width = var3.width > 0 ? var3.width : 1;
      this.prevWindowHeight = this.height = var3.height > 0 ? var3.height : 1;
      GLFW.glfwDefaultWindowHints();
      if (Config.isAntiAlias()) {
         GLFW.glfwWindowHint(135181, Config.getAaLevel());
      }

      GLFW.glfwWindowHint(139265, 196609);
      GLFW.glfwWindowHint(139275, 221185);
      GLFW.glfwWindowHint(139266, 2);
      GLFW.glfwWindowHint(139267, 0);
      GLFW.glfwWindowHint(139272, 0);
      long var8 = 0L;
      if (Reflector.earlyProgressHandOffWindow.3ч()) {
         Object var10 = Reflector.getStaticField(Reflector.earlyProgressVisualizationInstance);
         var8 = Reflector.invokeLong(
            var10,
            Reflector.earlyProgressHandOffWindow,
            (IntSupplier)() -> this.width,
            (IntSupplier)() -> this.height,
            (Supplier<String>)() -> var5,
            (LongSupplier)() -> this.fullscreen && var7 != null ? var7.getMonitorPointer() : 0L
         );
         if (Config.isAntiAlias()) {
            GLFW.glfwDestroyWindow(var8);
            var8 = 0L;
         }
      }

      if (var8 != 0L) {
         this.handle = var8;
      } else {
         this.handle = GLFW.glfwCreateWindow(this.width, this.height, var5, this.fullscreen && var7 != null ? var7.getMonitorPointer() : 0L, 0L);
      }

      if (var7 != null) {
         кК var12 = var7.getVideoModeOrDefault(this.fullscreen ? this.videoMode : Optional.empty());
         this.prevWindowX = this.windowX = var7.getVirtualPosX() + var12.getWidth() / 2 - this.width / 2;
         this.prevWindowY = this.windowY = var7.getVirtualPosY() + var12.getHeight() / 2 - this.height / 2;
      } else {
         int[] var13 = new int[1];
         int[] var11 = new int[1];
         GLFW.glfwGetWindowPos(this.handle, var13, var11);
         this.prevWindowX = this.windowX = var13[0];
         this.prevWindowY = this.windowY = var11[0];
      }

      GLFW.glfwMakeContextCurrent(this.handle);
      GL.createCapabilities();
      this.updateVideoMode();
      this.updateFramebufferSize();
      GLFW.glfwSetFramebufferSizeCallback(this.handle, this::onFramebufferSizeUpdate);
      GLFW.glfwSetWindowPosCallback(this.handle, this::onWindowPosUpdate);
      GLFW.glfwSetWindowSizeCallback(this.handle, this::onWindowSizeUpdate);
      GLFW.glfwSetWindowFocusCallback(this.handle, this::onWindowFocusUpdate);
      GLFW.glfwSetCursorEnterCallback(this.handle, this::onWindowEnterUpdate);
   }

   public void setRawMouseInput(boolean var1) {
      Я4.setRawMouseInput(this.handle, var1);
   }

   public void flipFrame() {
      RenderSystem.flipBuffers(this.handle);
      if (this.fullscreen != this.lastFullscreen) {
         this.lastFullscreen = this.fullscreen;
         this.toggleFullscreen(this.vsync);
      }
   }

   public void update() {
      if (this.fullscreen && this.videoModeChanged) {
         this.videoModeChanged = false;
         this.updateVideoMode();
         this.mc.updateWindowSize();
      }
   }

   private void updateVideoMode() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      boolean var1 = GLFW.glfwGetWindowMonitor(this.handle) != 0L;
      if (this.fullscreen) {
         6ф var2 = this.monitorHandler.getMonitor(this);
         if (var2 == null) {
            LOGGER.warn("Failed to find suitable monitor for fullscreen mode");
            this.fullscreen = false;
         } else {
            кК var3 = var2.getVideoModeOrDefault(this.videoMode);
            if (!var1) {
               this.prevWindowX = this.windowX;
               this.prevWindowY = this.windowY;
               this.prevWindowWidth = this.width;
               this.prevWindowHeight = this.height;
            }

            this.windowX = 0;
            this.windowY = 0;
            this.width = var3.getWidth();
            this.height = var3.getHeight();
            GLFW.glfwSetWindowMonitor(this.handle, var2.getMonitorPointer(), this.windowX, this.windowY, this.width, this.height, var3.getRefreshRate());
         }
      } else {
         this.windowX = this.prevWindowX;
         this.windowY = this.prevWindowY;
         this.width = this.prevWindowWidth;
         this.height = this.prevWindowHeight;
         GLFW.glfwSetWindowMonitor(this.handle, 0L, this.windowX, this.windowY, this.width, this.height, -1);
      }
   }

   public int getScaledHeight() {
      return this.scaledHeight;
   }

   public int calcGuiScale(int var1, boolean var2) {
      int var3 = 1;

      while (
         var3 != var1
            && var3 < this.framebufferWidth
            && var3 < this.framebufferHeight
            && this.framebufferWidth / (var3 + 1) >= 320
            && this.framebufferHeight / (var3 + 1) >= 240
      ) {
         var3++;
      }

      if (var2 && var3 % 2 != 0) {
         var3++;
      }

      return var3;
   }

   private void onWindowFocusUpdate(long var1, boolean var3) {
      if (var1 == this.handle) {
         this.mc.setGameFocused(var3);
      }
   }

   public static void рБ() {
      LOGGER = LogManager.getLogger();
   }

   public void setRenderPhase(String var1) {
      this.renderPhase = var1;
      if (var1.equals("Startup")) {
         TextureUtils.registerTickableTextures();
      }
   }

   public int getLimitFramerate() {
      return this.framerateLimit;
   }

   public int getWindowY() {
      return this.windowY;
   }

   public static void checkGlfwError(BiConsumer var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      MemoryStack var1 = MemoryStack.stackPush();
      PointerBuffer var2 = var1.mallocPointer(1);
      int var3 = GLFW.glfwGetError(var2);
      if (var3 != 0) {
         long var4 = var2.get();
         String var6 = var4 == 0L ? "" : MemoryUtil.memUTF8(var4);
         var0.accept(var3, var6);
      }

      if (var1 != null) {
         var1.close();
      }
   }

   private void onWindowSizeUpdate(long var1, int var3, int var4) {
      this.width = var3;
      this.height = var4;
   }

   public void setGuiScale(double var1) {
      this.guiScaleFactor = var1;
      int var3 = (int)((double)this.framebufferWidth / var1);
      this.scaledWidth = (double)this.framebufferWidth / var1 > (double)var3 ? var3 + 1 : var3;
      int var4 = (int)((double)this.framebufferHeight / var1);
      this.scaledHeight = (double)this.framebufferHeight / var1 > (double)var4 ? var4 + 1 : var4;
   }

   public int getWidth() {
      return this.width;
   }

   public void setVideoMode(Optional var1) {
      boolean var2 = !var1.equals(this.videoMode);
      this.videoMode = var1;
      if (var2) {
         this.videoModeChanged = true;
      }
   }

   private static void throwExceptionForGlError(int var0, long var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      String var3 = "GLFW error " + var0 + ": " + MemoryUtil.memUTF8(var1);
      TinyFileDialogs.tinyfd_messageBox(
         "Minecraft", var3 + ".\n\nPlease make sure you have up-to-date drivers (see aka.ms/mcdriver for instructions).", "ok", "error", false
      );
      throw new МЮ(var3);
   }

   public int scaledHeight() {
      boolean var1 = false;
      int var2 = (int)((double)this.framebufferHeight / 2.0);
      return (double)this.framebufferHeight / 2.0 > (double)var2 ? var2 + 1 : var2;
   }

   public void setVsync(boolean var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      this.vsync = var1;
      GLFW.glfwSwapInterval(var1 ? 1 : 0);
   }

   public void toggleFullscreen() {
      this.fullscreen = !this.fullscreen;
   }

   public int getFramebufferWidth() {
      return this.framebufferWidth;
   }

   public int getRefreshRate() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GlfwUtil.getDisplayRefreshRate(this);
   }

   public int scaledWidth() {
      boolean var1 = false;
      int var2 = (int)((double)this.framebufferWidth / 2.0);
      return (double)this.framebufferWidth / 2.0 > (double)var2 ? var2 + 1 : var2;
   }

   public float getHalfHeight() {
      return (float)this.framebufferHeight / 2.0F;
   }

   public float getHalfWidth() {
      return (float)this.framebufferWidth / 2.0F;
   }

   public long getHandle() {
      return this.handle;
   }

   private void onWindowEnterUpdate(long var1, boolean var3) {
      if (var3) {
         this.mc.ignoreFirstMove();
      }
   }

   public 6ф getMonitor() {
      return this.monitorHandler.getMonitor(this);
   }

   private void onFramebufferSizeUpdate(long var1, int var3, int var4) {
      if (var1 == this.handle) {
         int var5 = this.getFramebufferWidth();
         int var6 = this.getFramebufferHeight();
         if (var3 != 0 && var4 != 0) {
            this.framebufferWidth = var3;
            this.framebufferHeight = var4;
            if (this.getFramebufferWidth() != var5 || this.getFramebufferHeight() != var6) {
               this.mc.updateWindowSize();
            }
         }
      }
   }

   public Optional getVideoMode() {
      return this.videoMode;
   }

   public int getWindowX() {
      return this.windowX;
   }

   private void setThrowExceptionOnGlError() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      GLFW.glfwSetErrorCallback(пЪ::throwExceptionForGlError);
   }
}
