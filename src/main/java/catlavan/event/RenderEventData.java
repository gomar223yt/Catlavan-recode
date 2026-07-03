package catlavan.event;

import catlavan.render.MatrixStack;
import java.lang.constant.Constable;
import sg.Ф8;
import sg.иМ;
import sg.пЪ;

public class RenderEventData extends Event implements Constable, Comparable {
   float partialTicks;
   пЪ modelData;
   MatrixStack renderType;
   иМ renderMode;
   Ф8 renderContext;

   public RenderEventData(float var1, MatrixStack var2, пЪ var3, иМ var4, Ф8 var5) {
      this.partialTicks = var1;
      this.modelData = var3;
      this.renderType = var2;
      this.renderMode = var4;
      this.renderContext = var5;
   }

   public boolean is3D() {
      return this.renderMode == иМ.RENDER3D;
   }

   public boolean is2D() {
      return this.renderMode == иМ.RENDER2D;
   }
}
