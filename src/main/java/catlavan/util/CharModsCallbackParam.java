package catlavan.util;

import catlavan.render.GlStateToggle;
import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class CharModsCallbackParam implements Pointer, CallbackI, V, GLFWCharModsCallbackI {
   int stateId = -1;
   int index;
   GlStateToggle handler;

   public CharModsCallbackParam(int var1, int var2) {
      this.index = var1;
      this.handler = new GlStateToggle(var2);
   }
}
