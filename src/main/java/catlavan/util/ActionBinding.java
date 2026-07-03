package catlavan.util;

import catlavan.render.GlStateManager;
import java.util.function.Supplier;

public class ActionBinding implements Supplier {
   boolean enabled;
   int functionId;
   float referenceValue;

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public ActionBinding(boolean var1) {
      this(var1, 519, 0.0F);
   }

   public void apply() {
      if (!this.enabled) {
         GlStateManager.disableLogicOp();
      } else {
         GlStateManager.enableAlphaTestState();
         GlStateManager.alphaFunc(this.functionId, this.referenceValue);
      }
   }

   @Override
   public String toString() {
      return "enabled: " + this.enabled + ", func: " + this.functionId + ", ref: " + this.referenceValue;
   }

   public void enable() {
      this.enabled = true;
   }

   public ActionBinding() {
      this(false, 519, 0.0F);
   }

   public void method9575(ActionBinding var1) {
      this.enabled = var1.enabled;
      this.functionId = var1.functionId;
      this.referenceValue = var1.referenceValue;
   }

   public void set(boolean var1, int var2, float var3) {
      this.enabled = var1;
      this.functionId = var2;
      this.referenceValue = var3;
   }

   public float getReferenceValue() {
      return this.referenceValue;
   }

   public void disable() {
      this.enabled = false;
   }

   public void setFunction(int var1, float var2) {
      this.functionId = var1;
      this.referenceValue = var2;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public ActionBinding(boolean var1, int var2, float var3) {
      this.enabled = var1;
      this.functionId = var2;
      this.referenceValue = var3;
   }

   public int getFunctionId() {
      return this.functionId;
   }
}
