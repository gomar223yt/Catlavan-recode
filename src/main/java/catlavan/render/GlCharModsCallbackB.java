package catlavan.render;

import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class GlCharModsCallbackB implements Pointer, CallbackI, V, GLFWCharModsCallbackI {
   GlStateToggle stateToggle = new GlStateToggle(3058);
   int param = 5379;

   private GlCharModsCallbackB() {
   }
}
