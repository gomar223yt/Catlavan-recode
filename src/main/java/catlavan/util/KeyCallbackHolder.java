package catlavan.util;

import catlavan.render.GlStateToggle;
import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.NativeResource;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class KeyCallbackHolder implements AutoCloseable, Pointer, NativeResource, CallbackI, V, GLFWKeyCallbackI {
   GlStateToggle handler = new GlStateToggle(2903);
   int keyCode = 1032;
   int actionCode = 5634;

   private KeyCallbackHolder() {
   }
}
