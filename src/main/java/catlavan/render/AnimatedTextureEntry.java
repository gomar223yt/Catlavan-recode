package catlavan.render;

import catlavan.event.Event;
import java.util.function.Function;
import sg.пЪ;

public class AnimatedTextureEntry extends Event implements Function {
   float frameTime;
   MatrixStack textureRef;
   пЪ sprite;
   double startValue;
   double endValue;

   public float getFrameTime() {
      return this.frameTime;
   }

   public AnimatedTextureEntry(MatrixStack var1, пЪ var2, float var3, double var4, double var6) {
      this.textureRef = var1;
      this.sprite = var2;
      this.frameTime = var3;
      this.startValue = var4;
      this.endValue = var6;
   }

   public MatrixStack getTextureRef() {
      return this.textureRef;
   }

   public void setFrameTime(float var1) {
      this.frameTime = var1;
   }

   public пЪ getSprite() {
      return this.sprite;
   }

   public void setSprite(пЪ var1) {
      this.sprite = var1;
   }

   public void method2554(MatrixStack var1) {
      this.textureRef = var1;
   }

   public double getEndValue() {
      return this.endValue;
   }

   public void setStartValue(double var1) {
      this.startValue = var1;
   }

   public double getStartValue() {
      return this.startValue;
   }

   public void setEndValue(double var1) {
      this.endValue = var1;
   }
}
