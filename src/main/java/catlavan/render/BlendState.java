package catlavan.render;

import java.util.function.Supplier;

public class BlendState implements Supplier {
   boolean enabled;
   int srcFactor;
   int dstFactor;
   int srcAlpha;
   int dstAlpha;

   public void apply() {
      if (!this.enabled) {
         GlStateManager.enableBlend();
      } else {
         GlStateManager.disableStencilTest();
         GlStateManager.scissor(this.srcFactor, this.dstFactor, this.srcAlpha, this.dstAlpha);
      }
   }

   public int getDstFactor() {
      return this.dstFactor;
   }

   public int getDstAlpha() {
      return this.dstAlpha;
   }

   public boolean isSeparateBlend() {
      return this.srcFactor != this.srcAlpha || this.dstFactor != this.dstAlpha;
   }

   public void copyFrom(BlendState var1) {
      this.enabled = var1.enabled;
      this.srcFactor = var1.srcFactor;
      this.dstFactor = var1.dstFactor;
      this.srcAlpha = var1.srcAlpha;
      this.dstAlpha = var1.dstAlpha;
   }

   public void setFactors(int var1, int var2, int var3, int var4) {
      this.srcFactor = var1;
      this.dstFactor = var2;
      this.srcAlpha = var3;
      this.dstAlpha = var4;
   }

   public BlendState(boolean var1) {
      this(var1, 1, 0);
   }

   public BlendState(boolean var1, int var2, int var3, int var4, int var5) {
      this.enabled = var1;
      this.srcFactor = var2;
      this.dstFactor = var3;
      this.srcAlpha = var4;
      this.dstAlpha = var5;
   }

   public void disable() {
      this.enabled = false;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int getSrcFactor() {
      return this.srcFactor;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public BlendState() {
      this(false, 1, 0);
   }

   public void set(boolean var1, int var2, int var3, int var4, int var5) {
      this.enabled = var1;
      this.srcFactor = var2;
      this.dstFactor = var3;
      this.srcAlpha = var4;
      this.dstAlpha = var5;
   }

   public BlendState(boolean var1, int var2, int var3) {
      this(var1, var2, var3, var2, var3);
   }

   public void setColorFactors(int var1, int var2) {
      this.srcFactor = var1;
      this.dstFactor = var2;
      this.srcAlpha = var1;
      this.dstAlpha = var2;
   }

   public void enable() {
      this.enabled = true;
   }

   public int getSrcAlpha() {
      return this.srcAlpha;
   }

   @Override
   public String toString() {
      return "enabled: "
         + this.enabled
         + ", src: "
         + this.srcFactor
         + ", dst: "
         + this.dstFactor
         + ", srcAlpha: "
         + this.srcAlpha
         + ", dstAlpha: "
         + this.dstAlpha;
   }
}
