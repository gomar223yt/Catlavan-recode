package catlavan.render;

import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class GlCharModsCallbackA implements Pointer, CallbackI, V, GLFWCharModsCallbackI {
   GlStateToggle stateToggleA = new GlStateToggle(32823);
   GlStateToggle stateToggleB = new GlStateToggle(10754);

   private GlCharModsCallbackA() {
   }
}
