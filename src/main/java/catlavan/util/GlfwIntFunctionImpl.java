package catlavan.util;

import catlavan.render.GlStateToggle;
import java.util.function.IntFunction;

class GlfwIntFunctionImpl implements IntFunction {
   GlStateToggle delegate = new GlStateToggle(3008);
   int keycode = 519;
   float floatState = -1.0F;

   private GlfwIntFunctionImpl() {
   }
}
