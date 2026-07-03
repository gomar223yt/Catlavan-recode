package catlavan.render;

import java.util.function.Supplier;

public class DepthTestState implements Supplier {
   boolean enabled;
   int depthFunc;

   public void method7527(DepthTestState var1) {
      this.enabled = var1.enabled;
      this.depthFunc = var1.depthFunc;
   }

   public void enable() {
      this.enabled = true;
   }

   public void setDepthFunc(int var1) {
      this.depthFunc = var1;
   }

   @Override
   public String toString() {
      return "enabled: " + this.enabled + ", mode: " + this.depthFunc;
   }

   public void setState(boolean var1, int var2) {
      this.enabled = var1;
      this.depthFunc = var2;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void disable() {
      this.enabled = false;
   }

   public DepthTestState() {
      this(false, 1029);
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public DepthTestState(boolean var1, int var2) {
      this.enabled = var1;
      this.depthFunc = var2;
   }

   public DepthTestState(boolean var1) {
      this(var1, 1029);
   }

   public int getDepthFunc() {
      return this.depthFunc;
   }
}
