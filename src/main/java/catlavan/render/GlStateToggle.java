package catlavan.render;

import java.util.function.IntFunction;
import org.lwjgl.opengl.GL11;

class GlStateToggle implements IntFunction {
   boolean enabled;
   int glCapability;

   public void setEnabled(boolean var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var1 != this.enabled) {
         this.enabled = var1;
         if (var1) {
            GL11.glEnable(this.glCapability);
         } else {
            GL11.glDisable(this.glCapability);
         }
      }
   }

   public void enable() {
      this.setEnabled(true);
   }

   public void disable() {
      this.setEnabled(false);
   }

   public GlStateToggle(int var1) {
      this.glCapability = var1;
   }
}
