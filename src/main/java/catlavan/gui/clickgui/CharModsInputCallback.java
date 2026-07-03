package catlavan.gui.clickgui;

import catlavan.util.CharModsCallbackParam;
import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class CharModsInputCallback implements Pointer, CallbackI, V, GLFWCharModsCallbackI {
   CharModsCallbackParam handler0 = new CharModsCallbackParam(8192, 3168);
   CharModsCallbackParam handler1 = new CharModsCallbackParam(8193, 3169);
   CharModsCallbackParam handler2 = new CharModsCallbackParam(8194, 3170);
   CharModsCallbackParam handler3 = new CharModsCallbackParam(8195, 3171);

   private CharModsInputCallback() {
   }
}
