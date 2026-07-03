package catlavan.render;

import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.NativeResource;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class GlfwKeyCallbackDepth implements AutoCloseable, Pointer, NativeResource, CallbackI, V, GLFWKeyCallbackI {
   GlStateToggle glStateRef = new GlStateToggle(2929);
   boolean enabled = true;
   int action = 513;

   private GlfwKeyCallbackDepth() {
   }
}
