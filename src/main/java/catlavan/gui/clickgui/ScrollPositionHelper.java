package catlavan.gui.clickgui;

import catlavan.gui.hud.DraggableHudElement;
import catlavan.module.combat.TargetComparator;
import catlavan.util.McContextHolder;
import sg.жм;
import sg.西ж;

public class ScrollPositionHelper implements McContextHolder {
   DraggableHudElement panel;
   static 西ж MC_INSTANCE;

   public ScrollPositionHelper(DraggableHudElement var1) {
      this.panel = var1;
   }

   public void render(TargetComparator var1) {
   }

   public void onGameTick(жм var1) {
   }

   protected float clampScrollOffset(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = var1;
      if (var5 > 0.0F) {
         float var10 = var3 + var5 - var4 + var6;
         var9 = Math.max(var1, var10 - var2);
      }

      float var12 = (float)MC_INSTANCE.getMainWindow().getFramebufferHeight() / var8;
      float var11 = Math.max(var1, var12 - var7 - var2);
      return Math.min(var9, var11);
   }
}
