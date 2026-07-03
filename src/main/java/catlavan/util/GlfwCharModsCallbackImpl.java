package catlavan.util;

import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class GlfwCharModsCallbackImpl implements Pointer, CallbackI, V, GLFWCharModsCallbackI {
   int keycode = 519;
   int modifiers = -1;

   private GlfwCharModsCallbackImpl() {
   }
}
