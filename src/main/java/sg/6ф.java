package sg;

import catlavan.render.RenderSystem;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWVidMode.Buffer;

public final class 6ф implements эТ {
   List videoModes;
   long monitorPointer;
   int virtualPosX;
   int virtualPosY;
   кК defaultVideoMode;

   public static кК getVideoMode(List var0, int var1, int var2) {
      for (кК var4 : var0) {
         if (var4.getWidth() == var1 && var4.getHeight() == var2) {
            return var4;
         }
      }

      return null;
   }

   public кК getVideoModeFromIndex(int var1) {
      return (кК)this.videoModes.get(var1);
   }

   @Override
   public String toString() {
      return String.format("Monitor[%s %sx%s %s]", this.monitorPointer, this.virtualPosX, this.virtualPosY, this.defaultVideoMode);
   }

   public void setup() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      this.videoModes.clear();
      Buffer var1 = GLFW.glfwGetVideoModes(this.monitorPointer);
      GLFWVidMode var2 = GLFW.glfwGetVideoMode(this.monitorPointer);
      кК var3 = new кК(var2);
      ArrayList var4 = new ArrayList();

      for (int var5 = var1.limit() - 1; var5 >= 0; var5--) {
         var1.position(var5);
         кК var6 = new кК(var1);
         if (var6.getRedBits() >= 8 && var6.getGreenBits() >= 8 && var6.getBlueBits() >= 8) {
            if (var6.getRefreshRate() < var3.getRefreshRate()) {
               var4.add(var6);
            } else {
               this.videoModes.add(var6);
            }
         }
      }

      var4.sort(new 4А().reversed());

      for (кК var10 : var4) {
         if (getVideoMode(this.videoModes, var10.getWidth(), var10.getHeight()) == null) {
            this.videoModes.add(var10);
         }
      }

      this.videoModes.sort(new 4А());
      int[] var9 = new int[1];
      int[] var11 = new int[1];
      GLFW.glfwGetMonitorPos(this.monitorPointer, var9, var11);
      this.virtualPosX = var9[0];
      this.virtualPosY = var11[0];
      GLFWVidMode var7 = GLFW.glfwGetVideoMode(this.monitorPointer);
      this.defaultVideoMode = new кК(var7);
   }

   public кК getDefaultVideoMode() {
      return this.defaultVideoMode;
   }

   public int getVideoModeCount() {
      return this.videoModes.size();
   }

   public long getMonitorPointer() {
      return this.monitorPointer;
   }

   public int getVirtualPosX() {
      return this.virtualPosX;
   }

   public int getVirtualPosY() {
      return this.virtualPosY;
   }

   public _ф/* $VF was: 6ф*/(long var1) {
      this.monitorPointer = var1;
      this.videoModes = Lists.newArrayList();
      this.setup();
   }

   public int getVideoModeIndex(кК var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      return this.videoModes.indexOf(var1);
   }

   public кК getVideoModeOrDefault(Optional var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      if (var1.isPresent()) {
         кК var2 = (кК)var1.get();

         for (кК var4 : this.videoModes) {
            if (var4.equals(var2)) {
               return var4;
            }
         }
      }

      return this.getDefaultVideoMode();
   }
}
