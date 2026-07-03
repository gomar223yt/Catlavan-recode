package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.render.RenderSorterInterface;
import sg.Ды;

public class SmoothPositionTracker implements RenderSorterInterface {
   Ды lastPos = null;
   long lastTime = System.currentTimeMillis();

   public Ды update(double var1, double var3, double var5) {
      if (this.lastPos == null) {
         this.lastPos = new Ды(var1, var3, var5);
         return this.lastPos;
      } else {
         long var7 = System.currentTimeMillis();
         long var9 = var7 - this.lastTime;
         if (var9 == 0L) {
            return this.lastPos;
         } else {
            this.lastTime = var7;
            if (Math.abs(var1 - this.lastPos.x) < 0.004 && Math.abs(var3 - this.lastPos.y) < 0.004 && Math.abs(var5 - this.lastPos.z) < 0.004) {
               return this.lastPos;
            } else {
               double var11 = (double)var9 * 0.001;
               var11 = Config.clampDouble(var11, 0.0, 1.0);
               double var13 = var1 - this.lastPos.x;
               double var15 = var3 - this.lastPos.y;
               double var17 = var5 - this.lastPos.z;
               double var19 = this.lastPos.x + var13 * var11;
               double var21 = this.lastPos.y + var15 * var11;
               double var23 = this.lastPos.z + var17 * var11;
               this.lastPos = new Ды(var19, var21, var23);
               return this.lastPos;
            }
         }
      }
   }
}
