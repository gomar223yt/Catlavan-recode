package catlavan.render;

import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.NativeResource;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class GlfwKeyCallbackBlend implements AutoCloseable, Pointer, NativeResource, CallbackI, V, GLFWKeyCallbackI {
   GlStateToggle glStateRef = new GlStateToggle(3042);
   int pressState = 1;
   int releaseState = 0;
   int enabledState = 1;
   int disabledState = 0;

   private GlfwKeyCallbackBlend() {
   }
}
