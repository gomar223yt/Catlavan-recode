package catlavan.util;

import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class CharModsCallbackHolder implements Pointer, CallbackI, V, GLFWCharModsCallbackI {
   GlfwCharModsCallbackImpl innerCallback = new GlfwCharModsCallbackImpl();
   int stateId = -1;
   int callbackId0 = 7680;
   int callbackId1 = 7680;
   int callbackId2 = 7680;

   private CharModsCallbackHolder() {
   }
}
