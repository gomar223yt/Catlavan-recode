package catlavan.config;

import catlavan.event.Event;
import catlavan.render.MatrixStack;
import java.util.Iterator;
import sg.П诶;

public class FloatOptionEntry extends Event implements Iterator {
   float value;
   П诶 color;
   MatrixStack mode;

   public void setValue(float var1) {
      this.value = var1;
   }

   public FloatOptionEntry(П诶 var1, MatrixStack var2, float var3) {
      this.color = var1;
      this.mode = var2;
      this.value = var3;
   }

   public void setColor(П诶 var1) {
      this.color = var1;
   }

   public MatrixStack getMode() {
      return this.mode;
   }

   public float getValue() {
      return this.value;
   }

   public П诶 getColor() {
      return this.color;
   }

   public void setMode(MatrixStack var1) {
      this.mode = var1;
   }
}
