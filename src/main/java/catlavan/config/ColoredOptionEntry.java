package catlavan.config;

import catlavan.event.Event;
import catlavan.render.MatrixStack;
import java.util.function.IntSupplier;
import sg.П诶;

public class ColoredOptionEntry extends Event implements IntSupplier {
   П诶 color;
   float value;
   MatrixStack mode;

   public void setColor(П诶 var1) {
      this.color = var1;
   }

   public void setValue(float var1) {
      this.value = var1;
   }

   public MatrixStack getMode() {
      return this.mode;
   }

   public П诶 getColor() {
      return this.color;
   }

   public float getValue() {
      return this.value;
   }

   public ColoredOptionEntry(П诶 var1, MatrixStack var2, float var3) {
      this.color = var1;
      this.mode = var2;
      this.value = var3;
   }

   public void setMode(MatrixStack var1) {
      this.mode = var1;
   }
}
